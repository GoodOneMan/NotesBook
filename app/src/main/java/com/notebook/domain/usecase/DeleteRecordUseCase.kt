package com.notebook.domain.usecase

import com.notebook.domain.repository.RecordRepository

class DeleteRecordUseCase(private val repository: RecordRepository) {
    operator fun invoke(id: Long){
        repository.deleteRecord(id)
    }
}