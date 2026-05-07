package com.notebook.domain.usecase

import com.notebook.domain.repository.RecordRepository

class GetAllRecordsUseCase(private val repository: RecordRepository) {
    operator fun invoke(): List<Record> {
        return repository.getAllRecords()
    }
}