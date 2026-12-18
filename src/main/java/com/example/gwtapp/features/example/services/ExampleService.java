package com.example.gwtapp.features.example.services;

import com.example.gwtapp.features.example.schemas.ExampleItemValidator;
import com.example.gwtapp.features.example.types.ExampleItem;
import java.util.List;

/** Business logic service supplying validated example items. */
public class ExampleService {

  public List<ExampleItem> getInitialItems() {
    List<ExampleItem> candidates =
        List.of(
            new ExampleItem(
                "stack",
                "Modern GWT Toolchain",
                "Built with org.gwtproject:gwt 2.13.1 and net.ltgt.gwt.maven:gwt-maven-plugin 1.3.0.",
                "active"),
            new ExampleItem(
                "style",
                "Tailwind CSS v4",
                "Compiled via @tailwindcss/cli with zero legacy tailwind.config.js boilerplate.",
                "ready"),
            new ExampleItem(
                "env",
                "Synced Environment Config",
                "EnvConfig.java is generated directly from .env with no hardcoded ports in Java.",
                "synced"),
            new ExampleItem(
                "quality",
                "Automated Quality Gates",
                "Spotless, Prettier, Husky v9, lint-staged, and Commitlint enforce repository standards.",
                "enabled"));
    return candidates.stream().filter(ExampleItemValidator::isValid).toList();
  }
}
