"""
Build Sprint Overview "Key highlights" bullets from sprint metrics.

Fill optional breakdown fields when you have them; omitted parts are skipped.
"""

from __future__ import annotations

from dataclasses import dataclass, field
from typing import Optional


@dataclass
class SprintHighlightInput:
    # Summary row (metric cards)
    reportable: int = 0
    completed: int = 0
    in_progress: int = 0
    adhoc_work: int = 0
    impediments: int = 0
    spilled: int = 0
    sprint_completion_pct: Optional[float] = None

    # Optional: ticket / Freshdesk-style line (omit if unknown)
    tickets_resolved: Optional[int] = None
    tickets_total: Optional[int] = None
    tickets_planned: Optional[int] = None
    tickets_added_after_start: Optional[int] = None
    tickets_channel_label: str = "Freshdesk"

    # Optional: adhoc detail
    adhoc_shipped: Optional[int] = None
    adhoc_total: Optional[int] = None
    adhoc_note: Optional[str] = None  # e.g. "8 client certifications"

    # Optional: impediment breakdown
    impediments_freshdesk: Optional[int] = None
    impediments_inside_epics: Optional[int] = None
    impediments_standalone: Optional[int] = None


def format_highlights(data: SprintHighlightInput) -> str:
    lines: list[str] = []

    if data.tickets_resolved is not None and data.tickets_total is not None:
        tail_parts: list[str] = []
        if data.tickets_planned is not None:
            tail_parts.append(f"{data.tickets_planned} planned")
        if data.tickets_added_after_start is not None:
            tail_parts.append(f"{data.tickets_added_after_start} added after sprint start")
        tail = ""
        if tail_parts:
            tail = " — " + ", ".join(tail_parts)
        lines.append(
            f"**{data.tickets_channel_label}:** "
            f"{data.tickets_resolved}/{data.tickets_total} tickets resolved at sprint close{tail}"
        )
    else:
        pct = data.sprint_completion_pct
        pct_bit = f" — {pct:g}% sprint completion" if pct is not None else ""
        lines.append(
            f"**Reportable items:** {data.completed}/{data.reportable} completed at sprint close"
            f"{pct_bit}; {data.in_progress} in progress (summary cards)"
        )

    if data.adhoc_shipped is not None and data.adhoc_total is not None:
        note = f" ({data.adhoc_note})" if data.adhoc_note else ""
        lines.append(
            f"**Adhoc work:** {data.adhoc_shipped}/{data.adhoc_total} unplanned items shipped{note} — tracked separately"
        )
    else:
        lines.append(
            f"**Adhoc work:** {data.adhoc_work} unplanned items in scope this sprint — tracked separately"
        )

    if (
        data.impediments_freshdesk is not None
        or data.impediments_inside_epics is not None
        or data.impediments_standalone is not None
    ):
        bits = []
        if data.impediments_freshdesk is not None:
            bits.append(f"{data.impediments_freshdesk} Freshdesk")
        if data.impediments_inside_epics is not None:
            bits.append(f"{data.impediments_inside_epics} inside epics")
        if data.impediments_standalone is not None:
            bits.append(f"{data.impediments_standalone} standalone")
        sep = " · "
        lines.append(f"**Impediments:** {data.impediments} flagged — {sep.join(bits)}")
    else:
        lines.append(f"**Impediments:** {data.impediments} flagged")

    lines.append(
        "**Spilled:** "
        f"{data.spilled} items carried into next sprint (excludes adhoc work and impediments)"
    )

    return "\n".join(f"- {line}" for line in lines)


# Values from your Sprint Overview metric row (2026-Q1 Sprint 2 example)
EXAMPLE_FROM_SLIDE = SprintHighlightInput(
    reportable=32,
    completed=32,
    in_progress=0,
    adhoc_work=0,
    impediments=0,
    spilled=0,
    sprint_completion_pct=100.0,
)

if __name__ == "__main__":
    print(format_highlights(EXAMPLE_FROM_SLIDE))
    print()
    print(
        "# Optional: when you have Freshdesk + breakdowns, use e.g.\n",
        format_highlights(
            SprintHighlightInput(
                reportable=32,
                completed=32,
                in_progress=0,
                adhoc_work=0,
                impediments=19,
                spilled=8,
                sprint_completion_pct=100.0,
                tickets_resolved=25,
                tickets_total=28,
                tickets_planned=21,
                tickets_added_after_start=7,
                adhoc_shipped=17,
                adhoc_total=20,
                adhoc_note="8 client certifications",
                impediments_freshdesk=2,
                impediments_inside_epics=15,
                impediments_standalone=2,
            )
        ),
        sep="",
    )
