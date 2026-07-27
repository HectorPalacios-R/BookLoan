package com.example.book_loanapi

data class Loan (
    val loanID: Int,
    val amount: String,
    val memberID: String,
    val message: String,
)
data class LoanPost(
    val Amount: String,
    val MemberID: String,
    val Message: String
)
