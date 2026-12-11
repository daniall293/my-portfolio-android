package com.personal.myportfolio.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.personal.myportfolio.core.PersianFormatter
import com.personal.myportfolio.data.FinanceDatabase
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable fun FinanceAccountsScreen(){
 val dao= remember { FinanceDatabase.get(LocalContext.current).dao() };val accounts by dao.accounts().collectAsState(initial=emptyList())
 Column(Modifier.fillMaxSize().padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
  ScreenTitle("حساب‌های بانکی","حساب‌ها از روی فرستنده پیامک ساخته می‌شوند")
  if(accounts.isEmpty()) Text("هنوز حسابی شناسایی نشده است. از بخش پیامک، فرستنده‌های بانکی را تنظیم و پیامک‌ها را وارد کنید.")
  LazyColumn(verticalArrangement=Arrangement.spacedBy(8.dp)){items(accounts){a->Card(Modifier.fillMaxWidth()){Column(Modifier.padding(16.dp)){Text(a.bankName,style=MaterialTheme.typography.titleMedium);Text(a.senderAddress);Text(if(a.latestBalance!=null) "موجودی پیامک: ${PersianFormatter.formatNumber(a.latestBalance)} ${a.balanceUnit}" else "هنوز موجودی معتبری در پیامک ثبت نشده است.")}}}}
 }
}

@Composable fun FinanceTransactionsScreen(){
 val dao= remember { FinanceDatabase.get(LocalContext.current).dao() };val rows by dao.transactions().collectAsState(initial=emptyList())
 val dateFormat= remember { SimpleDateFormat("yyyy/MM/dd HH:mm",Locale("fa")) }
 Column(Modifier.fillMaxSize().padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
  ScreenTitle("تراکنش‌ها","ثبت خودکار از پیامک‌های بانکی")
  if(rows.isEmpty()) Text("هنوز تراکنشی ثبت نشده است.")
  LazyColumn(verticalArrangement=Arrangement.spacedBy(8.dp)){items(rows){t->Card(Modifier.fillMaxWidth()){Column(Modifier.padding(14.dp)){Text(if(t.type=="INCOME")"واریز" else "برداشت",style=MaterialTheme.typography.titleMedium);Text("${PersianFormatter.formatNumber(t.amount)} ${t.unit}");Text(dateFormat.format(Date(t.occurredAt)),style=MaterialTheme.typography.bodySmall);Text(t.description,style=MaterialTheme.typography.bodySmall);if(t.reportedBalance!=null)Text("موجودی پس از تراکنش: ${PersianFormatter.formatNumber(t.reportedBalance)} ${t.unit}")}}}}
 }
}

@Composable fun FinanceDashboardScreen(){
 val dao= remember { FinanceDatabase.get(LocalContext.current).dao() }
 val accounts by dao.accounts().collectAsState(initial=emptyList())
 val transactions by dao.transactions().collectAsState(initial=emptyList())
 val balances=accounts.filter{it.latestBalance!=null&&it.balanceUnit!="نامشخص"}.groupBy{it.balanceUnit.orEmpty()}.mapValues{entry->entry.value.sumOf{it.latestBalance?:0L}}
 val monthStart= remember { java.util.Calendar.getInstance().apply{set(java.util.Calendar.DAY_OF_MONTH,1);set(java.util.Calendar.HOUR_OF_DAY,0);set(java.util.Calendar.MINUTE,0);set(java.util.Calendar.SECOND,0);set(java.util.Calendar.MILLISECOND,0)}.timeInMillis }
 val thisMonth=transactions.filter{it.occurredAt>=monthStart}
 val income=thisMonth.filter{it.type=="INCOME"}.groupBy{it.unit}.mapValues{e->e.value.sumOf{it.amount}}
 val expense=thisMonth.filter{it.type=="EXPENSE"}.groupBy{it.unit}.mapValues{e->e.value.sumOf{it.amount}}
 Column(Modifier.fillMaxSize().padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
  ScreenTitle("my portfolio","خلاصه مالی بر اساس پیامک‌های بانکی")
  Card(Modifier.fillMaxWidth()){Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(6.dp)){Text("موجودی تجمیعی حساب‌ها",style=MaterialTheme.typography.titleMedium);if(balances.isEmpty())Text("هنوز موجودی معتبری از پیامک دریافت نشده است.") else balances.forEach{(unit,value)->Text("${PersianFormatter.formatNumber(value)} $unit",style=MaterialTheme.typography.headlineSmall)}}}
  Card(Modifier.fillMaxWidth()){Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(6.dp)){Text("وضعیت این ماه",style=MaterialTheme.typography.titleMedium);Text("واریزها: ${if(income.isEmpty())"—" else income.entries.joinToString(" | "){PersianFormatter.formatNumber(it.value)+" "+it.key}}");Text("برداشت‌ها: ${if(expense.isEmpty())"—" else expense.entries.joinToString(" | "){PersianFormatter.formatNumber(it.value)+" "+it.key}}")}}
  Text("حساب‌های شناسایی‌شده: ${accounts.size}   |   تراکنش‌ها: ${transactions.size}",style=MaterialTheme.typography.bodyMedium)
  Text("آخرین تراکنش‌ها",style=MaterialTheme.typography.titleMedium)
  transactions.take(5).forEach{t->Card(Modifier.fillMaxWidth()){Row(Modifier.fillMaxWidth().padding(12.dp),horizontalArrangement=Arrangement.SpaceBetween){Text(if(t.type=="INCOME")"واریز" else "برداشت");Text("${PersianFormatter.formatNumber(t.amount)} ${t.unit}")}}}
 }
}
