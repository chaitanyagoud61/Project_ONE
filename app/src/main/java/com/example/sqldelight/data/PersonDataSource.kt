package com.example.sqldelight.data

import crashCourse.Person.PersonEntity
import kotlinx.coroutines.flow.Flow

interface PersonDataSource {

    suspend fun getPersonById(id: Long): PersonEntity?

    fun getAppPersons():Flow<List<PersonEntity>>

    suspend fun insertData(firstName: String, lastName: String):Int
}