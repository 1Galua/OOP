package com.example.oop

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposited $$amount successfully. New balance: $$balance")
        } else {
            println("Deposit failed. Amount must be positive.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrew $$amount completed, new balance: $$balance")
        } else {
            println("Withdrawal failed.")
        }
    }

    fun printInfo() {
        println("Account Number: $accountNumber")
        println("Owner Name: $ownerName")
        println("Current Balance: $$balance")
        println("----------------------------")
    }
}

class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Withdrawal failed! Limit is $500 per transaction.")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(accountNumber: String, ownerName: String, val transactionFee: Double = 2.0) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            deposit(-totalAmount)
            println("Withdrew $$amount + fee $$transactionFee = $$totalAmount. New balance: $${getBalance()}")
        } else {
            println("Withdrawal failed! Insufficient funds.")
        }
    }
}

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val savings = SavingsAccount("S101", "George G.")
        val vip = VIPAccount("V202", "Mariam A.")

        savings.deposit(1000.0)
        vip.deposit(1000.0)

        savings.withdraw(600.0)
        savings.withdraw(400.0)

        vip.withdraw(300.0)

        savings.printInfo()
        vip.printInfo()
    }
}

































}