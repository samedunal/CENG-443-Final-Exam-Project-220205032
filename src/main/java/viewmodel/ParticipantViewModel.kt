package com.example.ceng443_final.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.ceng443_final.data.entity.ParticipantEntity
import com.example.ceng443_final.repository.ParticipantRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ParticipantViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ParticipantRepository =
        ParticipantRepository.getInstance(application)

    private val _participants = MutableLiveData<List<ParticipantEntity>>()
    val participants: LiveData<List<ParticipantEntity>> = _participants

    private val _verifiedParticipant = MutableLiveData<ParticipantEntity?>()
    val verifiedParticipant: LiveData<ParticipantEntity?> = _verifiedParticipant

    fun loadAllParticipants() {
        viewModelScope.launch(Dispatchers.IO) {
            val list = repository.getAllParticipants()
            _participants.postValue(list)
        }
    }

    fun verifyParticipant(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val participant = repository.getParticipantById(id)
            _verifiedParticipant.postValue(participant)
        }
    }

    fun registerParticipant(participant: ParticipantEntity): LiveData<Boolean> {
        val result = MutableLiveData<Boolean>()

        viewModelScope.launch(Dispatchers.IO) {
            val exists = repository.getParticipantById(participant.userId) != null
            if (!exists) {
                repository.insertParticipant(participant)
            }
            result.postValue(!exists)
        }

        return result
    }
}
