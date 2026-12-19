package com.ponkotuy.http

import java.net.URLEncoder
import java.nio.charset.StandardCharsets

object HttpUtil {
  def params(base: String, kvs: (String, String)*): String = {
    if (kvs.isEmpty) base
    else {
      s"${ base }?${ kvs.map { (k, v) => s"${ encode(k) }=${ encode(v) }" }.mkString("&") }"
    }
  }

  private def encode(str: String): String = URLEncoder.encode(str, StandardCharsets.UTF_8)
}
