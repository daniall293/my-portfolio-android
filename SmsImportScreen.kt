package com.personal.myportfolio.ui.screens

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.personal.myportfolio.sms.SmsImportRepository
import kotlinx.coroutines.launch

@Composable fun SmsImportScreen(){
 val context= LocalContext.current;val scope= rememberCoroutineScope();val prefs=context.getSharedPreferences("sms_import",Context.MODE_PRIVATE)
 var senders by remember{mutableStateOf(prefs.getString("senders_text","")?:"")};var status by remember{mutableStateOf("برای فعال‌سازی، دسترسی پیامک را بدهید و شماره/سرشماره فرستنده‌های بانکی را وارد کنید.")};var busy by remember{mutableStateOf(false)}
 val permission= rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()){result->status=if(result.values.all{it})"دسترسی پیامک فعال شد." else "برای واردسازی، مجوز خواندن و دریافت پیامک لازم است."}
 Column(Modifier.fillMaxSize().padding(20.dp),verticalArrangement=Arrangement.spacedBy(14.dp)){
  ScreenTitle("واردسازی پیامک بانکی","پردازش محلی پیامک‌ها و ثبت خودکار تراکنش‌ها")
  Text("سرشماره‌ها یا شماره‌های فرستنده را با ویرگول جدا کنید. فقط پیامک‌های این فرستنده‌ها پردازش می‌شوند.",style=MaterialTheme.typography.bodyMedium)
  OutlinedTextField(value=senders,onValueChange={senders=it},modifier=Modifier.fillMaxWidth(),label={Text("فرستنده‌های مجاز")},minLines=2)
  Button(onClick={
   val list=senders.split(',', '،','\n').map{it.trim()}.filter{it.isNotBlank()}.toSet()
   prefs.edit().putString("senders_text",senders).putStringSet("senders",list).putBoolean("enabled",true).apply()
   val needed=listOf(Manifest.permission.READ_SMS,Manifest.permission.RECEIVE_SMS).filter{ContextCompat.checkSelfPermission(context,it)!=PackageManager.PERMISSION_GRANTED}
   if(needed.isEmpty())status="دریافت خودکار برای ${list.size} فرستنده فعال شد." else permission.launch(needed.toTypedArray())
  },modifier=Modifier.fillMaxWidth()){Text("ذخیره فرستنده‌ها و فعال‌سازی")}
  OutlinedButton(onClick={
   val needed=listOf(Manifest.permission.READ_SMS).filter{ContextCompat.checkSelfPermission(context,it)!=PackageManager.PERMISSION_GRANTED}
   if(needed.isNotEmpty()){permission.launch(needed.toTypedArray());return@OutlinedButton}
   val list=prefs.getStringSet("senders",emptySet()).orEmpty();if(list.isEmpty()){status="ابتدا حداقل یک فرستنده مجاز وارد کنید.";return@OutlinedButton}
   scope.launch{busy=true;try{val count=SmsImportRepository(context).importExisting(list);status="$count تراکنش جدید ذخیره شد. پیامک‌های تکراری نادیده گرفته شدند."}catch(e:Exception){status="خطا در خواندن پیامک‌ها: ${e.localizedMessage}"}finally{busy=false}}
  },modifier=Modifier.fillMaxWidth(),enabled=!busy){Text(if(busy)"در حال واردسازی…" else "واردسازی پیامک‌های قبلی")}
  Text(status,style=MaterialTheme.typography.bodyMedium)
  Text("نکته: پارسر اولیه الگوهای عمومی فارسی/انگلیسی را می‌شناسد. پیامک‌های با مبلغ یا واحد پول مبهم ذخیره می‌شوند فقط اگر نوع تراکنش و مبلغ قابل تشخیص باشد؛ واحد نامشخص جداگانه نگهداری می‌شود. هیچ پیامکی به سرور ارسال نمی‌شود.",style=MaterialTheme.typography.bodySmall)
 }
}
