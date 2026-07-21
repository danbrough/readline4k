package io.github.smyrgeorge.readline4k

import kotlin.experimental.ExperimentalNativeApi

actual val readlinePlatform: ReadlinePlatform = ReadlinePlatformNative


object ReadlinePlatformNative : ReadlinePlatform {
  @OptIn(ExperimentalNativeApi::class)
  override val isWindows: Boolean
    get() = Platform.osFamily == OsFamily.WINDOWS
}