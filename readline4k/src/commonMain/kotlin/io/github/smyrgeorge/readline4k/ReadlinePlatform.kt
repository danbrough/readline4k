package io.github.smyrgeorge.readline4k

interface ReadlinePlatform {
  val isWindows: Boolean
}

expect val readlinePlatform: ReadlinePlatform

