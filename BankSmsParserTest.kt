package com.personal.myportfolio.sms
import org.junit.Assert.*
import org.junit.Test
class BankSmsParserTest {
 @Test fun parsesPersianDigitsAndDeposit(){val p=BankSmsParser.parse("BankSender","واریز مبلغ ۱٬۲۵۰٬۰۰۰ ریال موجودی ۳٬۰۰۰٬۰۰۰ ریال",1000L);assertNotNull(p);assertEquals(1250000L,p!!.amount);assertEquals("INCOME",p.type);assertEquals("ریال",p.unit);assertEquals(3000000L,p.balance)}
 @Test fun rejectsOtp(){assertNull(BankSmsParser.parse("Bank","رمز پویا: ۱۲۳۴۵۶",1000L))}
 @Test fun rejectsNonTransaction(){assertNull(BankSmsParser.parse("Bank","موجودی حساب ۱۰۰۰ ریال",1000L))}
}
