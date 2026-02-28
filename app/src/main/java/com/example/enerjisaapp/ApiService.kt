package com.example.enerjisaapp

import retrofit2.http.GET

interface ApiService {
    @GET("versionproject/refs/heads/master/invoice.json")
    suspend fun getInvoices(): InvoiceResponse
}