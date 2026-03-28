package com.example.netflixclone.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import javax.inject.Inject
import com.example.datastore.NetflixDatastore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch


@HiltViewModel
class SessionViewModel @Inject constructor(private val dataStore: NetflixDatastore) : ViewModel() {
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn : StateFlow<Boolean> = _isLoggedIn

    init {
        checkLoginStatus()
    }

    private fun checkLoginStatus() {
        viewModelScope.launch {
            _isLoggedIn.value = dataStore.isLoggedIn().first()
        }
    }

    fun setLoginStatus(isLoggedIn : Boolean){
        viewModelScope.launch {
            dataStore.setLoggedIn(isLoggedIn)
            _isLoggedIn.value = isLoggedIn
        }
    }
}


