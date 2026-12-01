# this file is @generated
import typing as t

from ..serialization import StrEnum


class UsageSource(StrEnum):
    """Which store backs a consumption read.

    `Realtime` computes the window live from VictoriaMetrics (fresh to the last
    scrape, bounded by its retention). `History` reads the durable Postgres
    rollup (≤1h latency, survives TSDB eviction), the accounting source the PDF
    report is pinned to. Unless the caller names one, a read takes the live
    store when it still holds the whole window."""

    REALTIME = "realtime"
    HISTORY = "history"


UsageSourceLiteral: t.TypeAlias = t.Literal["realtime", "history"]
"""The values of :class:`UsageSource`, which arguments take as plain strings too."""
