package com.personal.myportfolio.sms
import java.security.MessageDigest

data class ParsedBankSms(val amount:Long,val unit:String,val type:String,val timestamp:Long,val balance:Long?,val bankName:String,val description:String)
object BankSmsParser {
 private val digits=mapOf('۰' to '0','۱' to '1','۲' to '2','۳' to '3','۴' to '4','۵' to '5','۶' to '6','۷' to '7','۸' to '8','۹' to '9','٠' to '0','١' to '1','٢' to '2','٣' to '3','٤' to '4','٥' to '5','٦' to '6','٧' to '7','٨' to '8','٩' to '9')
 private fun num(s:String)=s.map{digits[it]?:it}.joinToString("").replace(",","").replace("٬","").replace(" ","").toLongOrNull()
 private val amount=Regex("(?:مبلغ|واریز|برداشت|خرید|انتقال|deposit|withdrawal|payment|purchase)[^0-9۰-۹٠-٩]{0,20}([0-9۰-۹٠-٩][0-9۰-۹٠-٩,٬.]*)",RegexOption.IGNORE_CASE)
 private val balance=Regex("(?:موجودی|مانده|balance)[^0-9۰-۹٠-٩]{0,20}([0-9۰-۹٠-٩][0-9۰-۹٠-٩,٬.]*)",RegexOption.IGNORE_CASE)
 private val banks=listOf("ملی","ملت","صادرات","تجارت","کشاورزی","مسکن","رفاه","پارسیان","پاسارگاد","سامان","آینده","شهر","دی","اقتصادنوین","رسالت","سپه","پست بانک","گردشگری","سینا","کارآفرین","توسعه تعاون")
 fun parse(sender:String,body:String,time:Long):ParsedBankSms? {
  if(Regex("رمز.?پویا|رمز یکبار مصرف|کد تایید|کد تأیید|otp|verification code",RegexOption.IGNORE_CASE).containsMatchIn(body)) return null
  val type=when { Regex("واریز|دریافت|deposit|بستانکار",RegexOption.IGNORE_CASE).containsMatchIn(body)->"INCOME"; Regex("برداشت|خرید|پرداخت|انتقال وجه|withdrawal|purchase|payment|بدهکار",RegexOption.IGNORE_CASE).containsMatchIn(body)->"EXPENSE"; else->return null }
  val a=num(amount.find(body)?.groupValues?.get(1)?:return null)?.takeIf{it>0}?:return null
  val b=balance.find(body)?.groupValues?.get(1)?.let(::num)
  val unit=when { body.contains("تومان")->"تومان"; body.contains("ریال")->"ریال"; else->"نامشخص" }
  val bank=banks.firstOrNull{body.contains(it,true)||sender.contains(it,true)}?:"بانک ناشناس"
  return ParsedBankSms(a,unit,type,time,b,bank,body.take(240))
 }
 fun fingerprint(sender:String,body:String,time:Long)=MessageDigest.getInstance("SHA-256").digest("$sender|$body|$time".toByteArray()).joinToString(""){"%02x".format(it)}
}
