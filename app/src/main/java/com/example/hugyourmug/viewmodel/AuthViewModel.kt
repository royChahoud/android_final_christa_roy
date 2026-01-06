package com.example.hugyourmug.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.hugyourmug.data.repository.AuthRepository

class AuthViewModel : ViewModel() {

    private val repo = AuthRepository()

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _result = MutableLiveData<Pair<Boolean, String?>>()
    val result: LiveData<Pair<Boolean, String?>> = _result

    fun login(email: String, password: String) {
        _loading.value = true
        repo.login(email, password) { success, message ->
            _loading.postValue(false)
            _result.postValue(Pair(success, message))
        }
    }

    fun register(email: String, password: String) {
        _loading.value = true
        repo.register(email, password) { success, message ->
            _loading.postValue(false)
            _result.postValue(Pair(success, message))
        }
    }
}
