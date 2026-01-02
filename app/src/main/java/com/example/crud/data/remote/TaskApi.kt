package com.example.crud.data.remote

import com.example.crud.domain.model.Task
import retrofit2.Response
import retrofit2.http.*

interface TaskApi {
    // CREATE
    @POST("tasks2")
    suspend fun createTask(
        @Body task: Task
    ): Response<Task>

    // READ - All
    @GET("tasks2")
    suspend fun getTasks(): Response<List<Task>>

    // READ - By ID
    @GET("tasks2/{id}")
    suspend fun getTaskById(
        @Path("id") id: String
    ): Response<Task>

    // UPDATE
    @PUT("tasks2/{id}")
    suspend fun updateTask(
        @Path("id") id: String,
        @Body task: Task
    ): Response<Task>

    // DELETE
    @DELETE("tasks2/{id}")
    suspend fun deleteTask(
        @Path("id") id: String
    ): Response<Unit>
}
