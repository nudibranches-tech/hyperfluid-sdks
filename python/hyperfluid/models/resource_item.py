# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .inventory_kind import InventoryKind
    from .inventory_status import InventoryStatus


@dataclasses.dataclass(kw_only=True)
class ResourceItem(BaseModel):
    """The `ResourceItem` object."""

    id: str

    kind: InventoryKind

    name: str

    owner_is_me: bool

    status: InventoryStatus

    created_at: datetime | None = None

    harbor_id: UUID | None = None

    phase: str | None = None

    slug: str | None = None

    updated_at: datetime | None = None
