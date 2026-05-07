package com.notebook.domain.repository

interface RecordRepository {
    fun getAllRecords() : List<Record>
    fun getRecordById(id: Long) : Record
    fun addRecord(record: Record)
    fun updateRecord(record: Record)
    fun deleteRecord(id: Long)
}