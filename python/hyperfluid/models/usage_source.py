# this file is @generated
import typing as t

from ..serialization import StrEnum


class UsageSource(StrEnum):
    """Which store backs a consumption read.

    `Realtime` computes the window live from VictoriaMetrics (`increase()` over
    the gateway counters — fresh to the last scrape, bounded by vmsingle's 30d
    retention). `History` reads the durable Postgres rollup (≤1h latency,
    survives TSDB eviction) — the accounting source the PDF report is pinned to."""

    REALTIME = "realtime"
    HISTORY = "history"


UsageSourceLiteral: t.TypeAlias = t.Literal["realtime", "history"]
"""The values of :class:`UsageSource`, which arguments take as plain strings too."""
