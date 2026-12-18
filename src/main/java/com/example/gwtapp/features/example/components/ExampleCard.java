package com.example.gwtapp.features.example.components;

import com.example.gwtapp.components.ui.Badge;
import com.example.gwtapp.features.example.types.ExampleItem;
import elemental2.dom.DomGlobal;
import elemental2.dom.HTMLElement;

/** Presentational card component for an {@link ExampleItem}. */
public final class ExampleCard {

  private ExampleCard() {}

  public static HTMLElement create(ExampleItem item) {
    HTMLElement card = (HTMLElement) DomGlobal.document.createElement("article");
    card.className =
        "flex flex-col gap-2 rounded-xl border border-slate-800 bg-slate-900/70 p-5 shadow-sm";

    HTMLElement top = (HTMLElement) DomGlobal.document.createElement("div");
    top.className = "flex items-center justify-between gap-2";

    HTMLElement heading = (HTMLElement) DomGlobal.document.createElement("h2");
    heading.className = "text-base font-semibold text-white";
    heading.textContent = item.title();

    top.appendChild(heading);
    top.appendChild(Badge.create(item.status(), "sky"));

    HTMLElement body = (HTMLElement) DomGlobal.document.createElement("p");
    body.className = "text-sm leading-relaxed text-slate-400";
    body.textContent = item.description();

    card.appendChild(top);
    card.appendChild(body);
    return card;
  }
}
