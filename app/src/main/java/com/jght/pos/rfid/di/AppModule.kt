package com.jght.pos.rfid.di

import androidx.room.Room
import com.jght.pos.rfid.RfidViewModel
import com.jght.pos.rfid.data.MockRfidManager
import com.jght.pos.rfid.data.local.AppDatabase
import com.jght.pos.rfid.domain.RfidManager
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    // -- DATABASE --
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "rfid-app.db"
        ).build()
    }

    // -- DAO --
    single { get<AppDatabase>().assetDao() }

    // -- MANAGERS --
    single<RfidManager> { MockRfidManager() }

    // -- VIEWMODELS --
    viewModel { RfidViewModel(get()) }
}
