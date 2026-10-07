# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bifrost_event_dto import BifrostEventDto
    from .metrics_range import MetricsRange


@dataclasses.dataclass(kw_only=True)
class BifrostEventsResponse(BaseModel):
    """The `BifrostEventsResponse` object."""

    end: int

    events: list[BifrostEventDto]

    range: MetricsRange

    start: int

    next_cursor: str | None = None
    """Opaque cursor for the next page; `None` when this was the last page."""
