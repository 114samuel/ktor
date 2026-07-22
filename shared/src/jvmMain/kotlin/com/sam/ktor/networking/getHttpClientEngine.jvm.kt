package com.sam.ktor.networking

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.apache.Apache

actual fun getHttpClientEngine(): HttpClientEngine = Apache.create()
