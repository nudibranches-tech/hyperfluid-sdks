# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class StyleHistoryEntry(BaseModel):
    """The `StyleHistoryEntry` object."""

    action: str

    changed_at: datetime

    id: UUID

    after: t.Any = None

    before: t.Any = None

    change_id: UUID | None = None

    changed_by: UUID | None = None
    """Absent for what the platform did (`editors_cleared`)."""

    changed_by_name: str | None = None

    product_id: UUID | None = None

    version: int | None = None
