package io.github.smyrgeorge.readline4k


actual val readlinePlatform: ReadlinePlatform = ReadlinePlatformJVM

object ReadlinePlatformJVM : ReadlinePlatform {
  override val isWindows: Boolean = false
}