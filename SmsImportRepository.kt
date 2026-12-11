package com.personal.myportfolio.sms
import android.content.Context
import android.provider.Telephony
import com.personal.myportfolio.data.*

class SmsImportRepository(private val context:Context){
 private val dao=FinanceDatabase.get(context).dao()
 suspend fun importExisting(allowed:Set<String>):Int {
  var count=0
  val cols=arrayOf(Telephony.Sms.ADDRESS,Telephony.Sms.BODY,Telephony.Sms.DATE)
  context.contentResolver.query(Telephony.Sms.CONTENT_URI,cols,"type=?",arrayOf(Telephony.Sms.MESSAGE_TYPE_INBOX.toString()),"date DESC")?.use{c->
   val ai=c.getColumnIndexOrThrow(Telephony.Sms.ADDRESS);val bi=c.getColumnIndexOrThrow(Telephony.Sms.BODY);val ti=c.getColumnIndexOrThrow(Telephony.Sms.DATE)
   while(c.moveToNext()){val sender=c.getString(ai)?:continue;if(allowed.none{it.equals(sender,true)})continue;if(save(sender,c.getString(bi).orEmpty(),c.getLong(ti)))count++}
  };return count
 }
 suspend fun importOne(sender:String,body:String,time:Long)=save(sender,body,time)
 private suspend fun save(sender:String,body:String,time:Long):Boolean {
  val p=BankSmsParser.parse(sender,body,time)?:return false
  var account=dao.accountBySender(sender)
  if(account==null){val id=dao.insertAccount(BankAccountEntity(bankName=p.bankName,senderAddress=sender));account=dao.accountBySender(sender)?:return false}
  val id=dao.insertTransaction(FinanceTransactionEntity(accountId=account.id,amount=p.amount,unit=p.unit,type=p.type,occurredAt=time,description=p.description,smsFingerprint=BankSmsParser.fingerprint(sender,body,time),sourceAddress=sender,reportedBalance=p.balance))
  if(p.balance!=null&&p.unit!="نامشخص")dao.updateBalance(account.id,p.balance,p.unit,time)
  return id>0
 }
}
