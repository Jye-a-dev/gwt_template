package com.example.gwtapp.features.example.api;

import com.example.gwtapp.config.EnvConfig;
import elemental2.dom.DomGlobal;
import elemental2.dom.Response;
import elemental2.promise.Promise;

/** Browser Fetch API client bound to {@link EnvConfig#API_BASE_URL}. */
public final class ExampleApi {

  private ExampleApi() {}

  public static Promise<String> fetchExamplesJson() {
    return DomGlobal.fetch(EnvConfig.API_BASE_URL + "/examples").then(Response::text);
  }
}
