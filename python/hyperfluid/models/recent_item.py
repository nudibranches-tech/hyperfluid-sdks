# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .inventory_kind import InventoryKind


@dataclasses.dataclass(kw_only=True)
class RecentItem(BaseModel):
    """The `RecentItem` object."""

    at: datetime

    id: str

    kind: InventoryKind

    name: str

    harbor_id: UUID | None = None

    slug: str | None = None
