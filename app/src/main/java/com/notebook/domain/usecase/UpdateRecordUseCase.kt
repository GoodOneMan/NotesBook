package com.notebook.domain.usecase

import com.notebook.domain.repository.RecordRepository

class UpdateRecordUseCase(private val repository: RecordRepository) {
    operator fun invoke(record: Record){
        repository.updateRecord(record)
    }
}