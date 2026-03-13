package com.example.metroapp1.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.metroapp1.data.data_source.UserDataSource
import com.example.metroapp1.domain.model.User
import domain.model.RoutResult
import domain.usecases.FindRouteUseCase
import domain.usecases.GetDirectionUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MetroViewModel(
    private val findRouteUseCase: FindRouteUseCase,
    private val getDirectionUseCase: GetDirectionUseCase,
    private val userDataSource: UserDataSource
) : ViewModel() {

    private val _routeResult = MutableStateFlow<RoutResult?>(null)
    val routeResult = _routeResult.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _loginError = MutableStateFlow<String?>(null)
    val loginError = _loginError.asStateFlow()

    fun findRoute(start: String, end: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _routeResult.value = findRouteUseCase(start, end)
            _isLoading.value = false
        }
    }

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        val user = userDataSource.getUser(email)
        if (user != null && user.password == password) {
            _loginError.value = null
            onSuccess()
        } else {
            _loginError.value = "Invalid email or password"
        }
    }

    fun register(user: User, onSuccess: () -> Unit) {
        userDataSource.saveUser(user)
        onSuccess()
    }
}