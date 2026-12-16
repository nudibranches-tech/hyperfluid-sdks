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
class AttentionItem(BaseModel):
    """A resource that is failing, or has been in progress for too long."""

    id: str

    kind: InventoryKind

    name: str

    status: InventoryStatus

    harbor_id: UUID | None = None

    phase: str | None = None

    since: datetime | None = None
    """When the current phase began; absent where the source does not record it and the resource is past creation."""

    slug: str | None = None
