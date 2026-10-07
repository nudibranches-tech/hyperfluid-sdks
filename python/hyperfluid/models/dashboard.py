# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .dashboard_status import DashboardStatus
    from .dashboard_variable import DashboardVariable
    from .dashboard_widget import DashboardWidget


@dataclasses.dataclass(kw_only=True)
class Dashboard(BaseModel):
    """The `Dashboard` object."""

    created_at: datetime

    created_by: UUID

    id: UUID

    name: str

    organization_id: UUID

    spec_version: int

    status: DashboardStatus

    updated_at: datetime

    widgets: list[DashboardWidget]

    container_app_id: UUID | None = None
    """The Container App this dashboard belongs to, when it charts its custom
    metrics (issue #4727)."""

    description: str | None = None

    harbor_id: UUID | None = None

    refresh_interval_seconds: int | None = None
    """Auto-refresh cadence in seconds; `None` = manual only (issue #2958)."""

    variables: list[DashboardVariable] | None = None
    """Dashboard-level filters (issue #2948)."""
