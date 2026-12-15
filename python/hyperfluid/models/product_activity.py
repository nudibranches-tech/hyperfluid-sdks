# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .activity_event import ActivityEvent


@dataclasses.dataclass(kw_only=True)
class ProductActivity(BaseModel):
    """What `GET products/{id}/events` returns."""

    events: list[ActivityEvent]
    """The newest first."""

    truncated: bool
    """Older Change events exist than the 500 read."""
