package com.example.gwtapp.features.example.schemas;

import com.example.gwtapp.features.example.types.ExampleItem;

/** Input validation helpers for {@link ExampleItem}. */
public final class ExampleItemValidator {

  private ExampleItemValidator() {}

  public static boolean isValid(ExampleItem item) {
    return item != null
        && item.id() != null
        && !item.id().isBlank()
        && item.title() != null
        && !item.title().isBlank();
  }
}
