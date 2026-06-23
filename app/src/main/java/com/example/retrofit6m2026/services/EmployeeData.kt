package com.example.retrofit6m2026.services
import com.squareup.moshi.Json

data class EmployeeData(
    @Json(name = "data")
    var `data`: List<Data>?=null,
    @Json(name = "message")
    var message: String?=null,
    @Json(name = "status")
    var status: String? = null
){
    data class Data(
        @Json(name = "employee_age")
        var employeeAge: String? = null,
        @Json(name = "employee_name")
        var employeeName: String?= null,
        @Json(name = "employee_salary")
        var employeeSalary: String?= null,
        @Json(name = "id")
        var id: Int = 0,
        @Json(name = "profile_image")
        var profileImage: String?= null
    )
}