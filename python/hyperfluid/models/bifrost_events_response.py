# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bifrost_event_dto import BifrostEventDto


@dataclasses.dataclass(kw_only=True)
class BifrostEventsResponse(BaseModel):
    """The `BifrostEventsResponse` object."""

    end: int

    events: list[BifrostEventDto]

    range: str
    """The preset read (`1h`…), or `custom` for an explicit `from`/`to`."""

    start: int

    next_cursor: str | None = None
    """Opaque cursor for the next page; `None` when this was the last page."""
