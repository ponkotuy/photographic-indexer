package com.ponkotuy.http

import java.net.URI

class HttpUtilSuite extends munit.FunSuite {
  test("params encodes spaces and reserved characters so URI.create accepts them") {
    val url = HttpUtil.params("http://localhost:8000/text", "q" -> "青い 空&海")
    assertEquals(url, "http://localhost:8000/text?q=%E9%9D%92%E3%81%84+%E7%A9%BA%26%E6%B5%B7")
    URI.create(url)
  }

  test("params returns base as-is without kvs") {
    assertEquals(HttpUtil.params("http://example.com/a"), "http://example.com/a")
  }
}
