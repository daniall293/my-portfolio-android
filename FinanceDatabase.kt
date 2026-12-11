package com.personal.myportfolio.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName="bank_accounts", indices=[Index(value=["senderAddress"], unique=true)])
data class BankAccountEntity(@PrimaryKey(autoGenerate=true) val id:Long=0, val bankName:String, val senderAddress:String, val latestBalance:Long?=null, val balanceUnit:String?=null, val balanceAt:Long?=null)

@Entity(tableName="transactions", indices=[Index(value=["smsFingerprint"], unique=true), Index(value=["accountId"])])
data class FinanceTransactionEntity(@PrimaryKey(autoGenerate=true) val id:Long=0, val accountId:Long, val amount:Long, val unit:String, val type:String, val occurredAt:Long, val description:String, val smsFingerprint:String, val sourceAddress:String, val reportedBalance:Long?=null)

@Dao interface FinanceDao {
 @Query("SELECT * FROM bank_accounts ORDER BY bankName") fun accounts():Flow<List<BankAccountEntity>>
 @Query("SELECT * FROM transactions ORDER BY occurredAt DESC") fun transactions():Flow<List<FinanceTransactionEntity>>
 @Query("SELECT * FROM bank_accounts WHERE senderAddress=:sender LIMIT 1") suspend fun accountBySender(sender:String):BankAccountEntity?
 @Insert(onConflict=OnConflictStrategy.IGNORE) suspend fun insertAccount(a:BankAccountEntity):Long
 @Insert(onConflict=OnConflictStrategy.IGNORE) suspend fun insertTransaction(t:FinanceTransactionEntity):Long
 @Query("UPDATE bank_accounts SET latestBalance=:balance,balanceUnit=:unit,balanceAt=:at WHERE id=:id AND (balanceAt IS NULL OR balanceAt <= :at)") suspend fun updateBalance(id:Long,balance:Long,unit:String,at:Long)
}

@Database(entities=[BankAccountEntity::class,FinanceTransactionEntity::class],version=1,exportSchema=false)
abstract class FinanceDatabase:RoomDatabase(){
 abstract fun dao():FinanceDao
 companion object { @Volatile private var instance:FinanceDatabase?=null; fun get(c:Context)=instance?: synchronized(this){instance?:Room.databaseBuilder(c.applicationContext,FinanceDatabase::class.java,"portfolio_finance.db").build().also{instance=it}} }
}
