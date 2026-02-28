package com.example.enerjisaapp

data class InvoiceResponse(
    val totalPrice: String,
    val totalPriceCount: Int,
    val list: List<Contract>,
    val invoices: List<Invoice>
)

data class Contract(
    val company: String,
    val installationNumber: String,
    val contractAccountNumber: String,
    val amount: String,
    val address: String
)

data class Invoice(
    val installationNumber: String,
    val dueDate: String,
    val amount: String,
    val documentNumber: String
)
