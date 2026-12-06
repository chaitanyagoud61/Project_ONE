package com.example.sqldelight.data

import com.example.sqldelight.MyDatabase
import crashCourse.Person.PersonEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class PersondataSorceImpl(
    db: MyDatabase
) : PersonDataSource {

    private val queries = db.personEntityQueries
    override suspend fun getPersonById(id: Long): PersonEntity? {
        TODO("Not yet implemented")
    }

    override fun getAppPersons(): Flow<List<PersonEntity>> {
        TODO("Not yet implemented")
    }

    override suspend fun insertData(firstName: String, lastName: String): Int {
        return withContext(Dispatchers.IO) {

            queries.transactionWithResult {
                queries.insertPerson(firstName, lastName)
                queries.lastInsertedId().executeAsOne().toInt()
            }
        }
    }


}