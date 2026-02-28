package com.example.enerjisaapp

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch



class InvoiceViewModel(private val context: Context) : ViewModel() {


    private val _contracts = MutableStateFlow<List<Contract>>(emptyList())
    val contracts: StateFlow<List<Contract>> = _contracts

    private val _totalPrice = MutableStateFlow<String?>(null)  // Başlangıçta null
    val totalPrice: StateFlow<String?> = _totalPrice

    private val _totalPriceCount1 = MutableStateFlow(0)
    val totalPriceCount1: StateFlow<Int> = _totalPriceCount1

    private val _totalPriceCount2 = MutableStateFlow(0)
    val totalPriceCount2: StateFlow<Int> = _totalPriceCount2

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _invoices = MutableStateFlow<List<Invoice>>(emptyList()) // yeni eklendi
    val invoices: StateFlow<List<Invoice>> = _invoices

    // Yeni filteredInvoices state'ini ekleyelim
    private val _filteredInvoices = MutableStateFlow<List<Invoice>>(emptyList())
    val filteredInvoices: StateFlow<List<Invoice>> = _filteredInvoices

    // Farklı bir installationNumber için verileri tutmak için yeni bir state
    private val _filteredInvoices2 = MutableStateFlow<List<Invoice>>(emptyList())
    val filteredInvoices2: StateFlow<List<Invoice>> = _filteredInvoices2


    init {
        fetchContracts()
    }

    private fun fetchContracts() {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getInvoices()
                val filtered = response.list.filter {
                    it.company == "Evim" || it.company == "İş Yerim"
                }
                _contracts.value = filtered

                // 4012312871 numarasına ait faturaları filtrele
                val filteredInvoices = response.invoices.filter {
                    it.installationNumber == "4012312871"
                }
                _filteredInvoices.value = filteredInvoices

                // 4012310284 numarasına ait faturaları filtrele
                val filteredInvoices2 = response.invoices.filter {
                    it.installationNumber == "4012310284"
                }
                _filteredInvoices2.value = filteredInvoices2


                // totalPrice'ı da burada alıyoruz
                _totalPrice.value = response.totalPrice

                //totalPriceCount
                _totalPriceCount1.value = response.invoices.count { it.installationNumber == "4012312871" }
                _totalPriceCount2.value = response.invoices.count { it.installationNumber == "4012310284" }


            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value=false
            }
        }
    }
}




