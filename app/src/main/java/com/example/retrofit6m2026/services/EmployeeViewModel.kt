package com.example.retrofit6m2026.services

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class EmployeeViewModel: ViewModel() {
    private val _getEmployee = mutableStateOf<EmployeeData?>(null)
    val getEmployee  : State<EmployeeData?> = _getEmployee


    fun getEmployee(){
        viewModelScope.launch {
            try {
                val result = RetrofitObject.api.getEmployee()
                _getEmployee.value = result
            }catch (e: Exception){
                println("Check Exception of get EMployee: ${e.message}")
            }
        }
    }

}