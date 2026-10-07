# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .dashboard_status import DashboardStatus


@dataclasses.dataclass(kw_only=True)
class DashboardSummary(BaseModel):
    """List-item projection — widgets omitted so the list page stays light."""

    created_at: datetime

    created_by: UUID

    id: UUID

    name: str

    organization_id: UUID

    status: DashboardStatus

    updated_at: datetime

    widget_count: int

    container_app_id: UUID | None = None

    deleted_at: datetime | None = None
    """Set on trash listings only."""

    description: str | None = None

    harbor_id: UUID | None = None
