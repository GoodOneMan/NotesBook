package com.notebook.domain.usecase

import com.notebook.domain.repository.RecordRepository

class AddRecordUseCase(private val repository: RecordRepository) {
    operator fun invoke(record: Record){
        repository.addRecord(record)
    }
}