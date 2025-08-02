package com.example.documentgenerator.invoicegenerator.module.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Company
import kotlinx.coroutines.flow.Flow

@Dao
interface CompanyDao {
    @Query("SELECT * FROM company")
    fun getAllCompanies() : Flow<List<Company>>
//    fun getAllCompanies() : Company

    @Query("SELECT * FROM company WHERE companyId LIKE :companyId")
    fun loadAllCompaniesById(companyId : IntArray) : List<Company>

    @Query("SELECT * FROM company WHERE company_name LIKE :company_name")
    fun findCompanyByName(company_name :String): Company

    @Query("SELECT * FROM company WHERE company_name = :company_name LIMIT 1")
    fun getCompanyByName(company_name: String): Company?


    @Insert
    fun insertCompany( company: Company)

    @Delete
    fun delete(company:Company)
}