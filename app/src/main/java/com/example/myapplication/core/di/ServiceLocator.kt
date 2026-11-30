package com.example.myapplication.core.di

import android.content.Context
import com.example.myapplication.core.datastore.SessionManager
import com.example.myapplication.core.network.ApiClient
import com.example.myapplication.data.repository.AdminRepository
import com.example.myapplication.data.repository.AuthRepository
import com.example.myapplication.data.repository.GameRepository

object ServiceLocator {
    @Volatile
    private var sessionManager: SessionManager? = null
    @Volatile
    private var authRepository: AuthRepository? = null
    @Volatile
    private var gameRepository: GameRepository? = null
    @Volatile
    private var adminRepository: AdminRepository? = null

    fun provideSessionManager(context: Context): SessionManager {
        return sessionManager ?: synchronized(this) {
            sessionManager ?: SessionManager(context.applicationContext).also { sessionManager = it }
        }
    }

    fun provideAuthRepository(context: Context): AuthRepository {
        return authRepository ?: synchronized(this) {
            val sm = provideSessionManager(context)
            val api = ApiClient.getApiService(sm)
            authRepository ?: AuthRepository(api, sm).also { authRepository = it }
        }
    }

    fun provideGameRepository(context: Context): GameRepository {
        return gameRepository ?: synchronized(this) {
            val sm = provideSessionManager(context)
            val api = ApiClient.getApiService(sm)
            gameRepository ?: GameRepository(api).also { gameRepository = it }
        }
    }

    fun provideAdminRepository(context: Context): AdminRepository {
        return adminRepository ?: synchronized(this) {
            val sm = provideSessionManager(context)
            val api = ApiClient.getApiService(sm)
            val gameRepo = provideGameRepository(context)
            adminRepository ?: AdminRepository(api, gameRepo).also { adminRepository = it }
        }
    }
}
