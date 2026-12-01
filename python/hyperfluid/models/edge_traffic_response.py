# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .drop_reason_count import DropReasonCount
    from .traffic_point import TrafficPoint
    from .traffic_scope import TrafficScope


@dataclasses.dataclass(kw_only=True)
class EdgeTrafficResponse(BaseModel):
    """The traffic of one edge over a window."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    available: bool
    """`false` when the metrics store could not answer in time: nothing is
    known, which is not the same as no traffic."""

    drop_reasons: list[DropReasonCount]

    drop_reasons_available: bool
    """Whether the store says why flows were dropped (it does for a pair, not
    for the flows to the world)."""

    dropped_per_sec: list[TrafficPoint]

    forwarded_per_sec: list[TrafficPoint]
    """Forwarded flows a second, each point a rate over `max(step, 120 s)`."""

    from_: datetime

    matched: bool
    """At least one series matched the selectors. `false` with `available`: the
    workload mapping missed, or nothing flowed."""

    scope: TrafficScope

    step_secs: int

    to: datetime

    dropped_total: int | None = None

    forwarded_total: int | None = None
    """Forwarded flows over the whole window."""
