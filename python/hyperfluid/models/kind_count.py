# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .inventory_kind import InventoryKind


@dataclasses.dataclass(kw_only=True)
class KindCount(BaseModel):
    """How many resources of one kind, in one environment, are in each state."""

    failing: int

    in_progress: int

    kind: InventoryKind

    running: int

    stopped: int

    unknown: int

    harbor_id: UUID | None = None
    """`null` for a kind that belongs to no environment."""
