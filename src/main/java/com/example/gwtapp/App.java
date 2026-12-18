package com.example.gwtapp;

import com.example.gwtapp.components.ui.Badge;
import com.example.gwtapp.config.EnvConfig;
import com.example.gwtapp.features.example.components.ExampleCard;
import com.example.gwtapp.features.example.services.ExampleService;
import com.google.gwt.core.client.EntryPoint;
import elemental2.dom.DomGlobal;
import elemental2.dom.Element;
import elemental2.dom.HTMLElement;

/** Thin GWT entry point delegating UI rendering to feature modules. */
public class App implements EntryPoint {

  @Override
  public void onModuleLoad() {
    Element root = DomGlobal.document.getElementById("root");
    if (root == null) {
      return;
    }

    HTMLElement container = (HTMLElement) DomGlobal.document.createElement("main");
    container.className = "mx-auto flex min-h-screen max-w-4xl flex-col gap-6 px-6 py-12";

    HTMLElement header = (HTMLElement) DomGlobal.document.createElement("header");
    header.className = "flex flex-col gap-3";

    HTMLElement badges = (HTMLElement) DomGlobal.document.createElement("div");
    badges.className = "flex flex-wrap items-center gap-2";
    badges.appendChild(Badge.create("GWT 2.13.1", "emerald"));
    badges.appendChild(Badge.create("Elemental2 1.4.0", "sky"));
    badges.appendChild(Badge.create("Tailwind CSS v4", "violet"));
    badges.appendChild(Badge.create(EnvConfig.APP_ENV, "slate"));

    HTMLElement title = (HTMLElement) DomGlobal.document.createElement("h1");
    title.className = "text-3xl font-bold tracking-tight text-white";
    title.textContent = EnvConfig.APP_NAME;

    HTMLElement subtitle = (HTMLElement) DomGlobal.document.createElement("p");
    subtitle.className = "text-sm text-slate-400";
    subtitle.textContent =
        "Configured for " + EnvConfig.APP_URL + " · API base: " + EnvConfig.API_BASE_URL;

    header.appendChild(badges);
    header.appendChild(title);
    header.appendChild(subtitle);
    container.appendChild(header);

    ExampleService service = new ExampleService();
    HTMLElement grid = (HTMLElement) DomGlobal.document.createElement("section");
    grid.className = "grid gap-4 sm:grid-cols-2";
    service.getInitialItems().forEach(item -> grid.appendChild(ExampleCard.create(item)));

    container.appendChild(grid);
    root.appendChild(container);
  }
}
