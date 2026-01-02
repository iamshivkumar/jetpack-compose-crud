package com.example.crud.di

import com.example.crud.data.remote.TaskApi
import com.example.crud.data.repository.TaskRepositoryImpl
import com.example.crud.domain.repository.TaskRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideTaskRepository(
        api: TaskApi
    ): TaskRepository = TaskRepositoryImpl(api)


}
