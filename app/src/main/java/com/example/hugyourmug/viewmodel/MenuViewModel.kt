package com.example.hugyourmug.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.hugyourmug.data.repository.MenuRepository
import com.example.hugyourmug.model.Category

class MenuViewModel : ViewModel() {

    private val repo = MenuRepository()

    private val _categories = MutableLiveData<List<Category>>(emptyList())
    val categories: LiveData<List<Category>> = _categories

    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    fun loadCategories() {
        _loading.value = true
        repo.getCategories { list, err ->
            _loading.postValue(false)
            if (err != null) {
                _error.postValue(err)
                _categories.postValue(emptyList())
            } else {
                _error.postValue(null)
                _categories.postValue(list)
            }
        }
    }
}
