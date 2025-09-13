package com.example.documentgenerator.invoicegenerator.module.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Company
import kotlinx.coroutines.flow.Flow

@Dao
interface CompanyDao {
    @Query("SELECT * FROM company")
    fun getAllCompanies() : Flow<List<Company>>
//    fun getAllCompanies() : Company

    @Query("SELECT * FROM company WHERE companyId LIKE :companyId")
    fun loadAllCompaniesById(companyId : IntArray) : List<Company>

    @Query("SELECT * FROM company WHERE companyId LIKE :companyId")
    fun getCompanyById(companyId : Int) : Flow<Company>

    @Query("SELECT * FROM company WHERE company_name LIKE :company_name")
    fun findCompanyByName(company_name :String): Company

    @Query("SELECT * FROM company WHERE company_name = :company_name LIMIT 1")
    fun getCompanyByName(company_name: String): Company?


    @Insert
    fun insertCompany( company: Company)

    @Query("UPDATE company SET company_name=:companyName, company_address=:companyAddress, company_contact_number=:companyContactNumber WHERE companyId=:companyId ")
    fun updateCompanyData(companyId:Int,companyName: String,companyAddress:String , companyContactNumber: String)

    @Delete
    fun delete(company:Company)

    @Query("DELETE FROM company WHERE company_name=:companyName")
    fun deleteByCompanyName(companyName: String)

    @Query("DELETE FROM company WHERE companyId=:companyId")
    fun deleteItem(companyId :Int)
}