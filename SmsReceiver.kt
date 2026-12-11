package com.personal.myportfolio.sms

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SmsReceiver:BroadcastReceiver(){
 override fun onReceive(context:Context,intent:Intent){
  if(intent.action!=Telephony.Sms.Intents.SMS_RECEIVED_ACTION)return
  val prefs=context.getSharedPreferences("sms_import",Context.MODE_PRIVATE)
  if(!prefs.getBoolean("enabled",false))return
  val allowed=prefs.getStringSet("senders",emptySet()).orEmpty()
  val pending = goAsync()
  CoroutineScope(Dispatchers.IO).launch {
   try {
    val messages=Telephony.Sms.Intents.getMessagesFromIntent(intent)
    val grouped=messages.groupBy{it.originatingAddress.orEmpty()}
    grouped.forEach{(sender,parts)->if(allowed.any{it.equals(sender,true)}){
     val body=parts.joinToString(""){it.messageBody.orEmpty()};val time=parts.minOfOrNull{it.timestampMillis}?:System.currentTimeMillis()
     SmsImportRepository(context).importOne(sender,body,time)
    }}
   } finally { pending.finish() }
  }
 }
}
