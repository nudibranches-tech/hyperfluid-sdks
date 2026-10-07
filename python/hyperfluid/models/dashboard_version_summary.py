# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DashboardVersionSummary(BaseModel):
    """The `DashboardVersionSummary` object."""

    created_at: datetime

    created_by: UUID

    name: str

    version_no: int

    widget_count: int
