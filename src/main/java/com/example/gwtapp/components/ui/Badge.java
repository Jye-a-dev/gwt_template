package com.example.gwtapp.components.ui;

import elemental2.dom.DomGlobal;
import elemental2.dom.HTMLElement;

/** Reusable pill badge component styled with Tailwind CSS utility classes. */
public final class Badge {

  private Badge() {}

  public static HTMLElement create(String label, String tone) {
    HTMLElement el = (HTMLElement) DomGlobal.document.createElement("span");
    String colorClasses =
        switch (tone) {
          case "emerald" -> "bg-emerald-500/15 text-emerald-300 ring-emerald-500/30";
          case "sky" -> "bg-sky-500/15 text-sky-300 ring-sky-500/30";
          case "violet" -> "bg-violet-500/15 text-violet-300 ring-violet-500/30";
          default -> "bg-slate-500/15 text-slate-300 ring-slate-500/30";
        };
    el.className =
        "inline-flex items-center rounded-full px-2.5 py-0.5 text-xs font-medium ring-1 ring-inset "
            + colorClasses;
    el.textContent = label;
    return el;
  }
}
