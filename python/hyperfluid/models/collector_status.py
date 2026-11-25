# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .collector_state import CollectorState


@dataclasses.dataclass(kw_only=True)
class CollectorStatus(BaseModel):
    """The `CollectorStatus` object."""

    lost_events: int
    """Events the relay reported lost in the last pass: the counts are a floor."""

    refused_edges: int
    """Edges the last pass could not keep because it reached its bound."""

    state: CollectorState

    uncovered_secs: int
    """Seconds at the start of the last pass's window that a node's Hubble
    ring buffer had already overwritten: traffic of those seconds on that
    node is missing. Any of these three above 0 means the map may be
    incomplete."""

    last_success_at: datetime | None = None
