package com.example.myapplication.data.dto

import com.google.gson.annotations.SerializedName

data class UserDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("email") val email: String,
    @SerializedName("role") val role: String? = "user",
    @SerializedName("created_at") val createdAt: String? = null
)

data class AuthResponseDto(
    @SerializedName("status") val status: String? = "success",
    @SerializedName("message") val message: String? = null,
    @SerializedName("access_token") val accessToken: String? = null,
    @SerializedName("token_type") val tokenType: String? = "Bearer",
    @SerializedName("user") val user: UserDto? = null
)

data class LoginRequestDto(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String
)

data class RegisterRequestDto(
    @SerializedName("name") val name: String,
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String,
    @SerializedName("password_confirmation") val passwordConfirmation: String
)

data class GenericApiResponseDto<T>(
    @SerializedName("status") val status: String? = "success",
    @SerializedName("message") val message: String? = null,
    @SerializedName("data") val data: T? = null
)
