# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .dashboard_variable import DashboardVariable
    from .dashboard_widget import DashboardWidget


@dataclasses.dataclass(kw_only=True)
class CreateDashboardRequest(BaseModel):
    """The `CreateDashboardRequest` object."""

    name: str

    container_app_id: UUID | None | Unset = UNSET
    """Attach the dashboard to a Container App of the same organization and
    Harbor (issue #4727)."""

    description: str | None | Unset = UNSET

    refresh_interval_seconds: int | None | Unset = UNSET

    variables: list[DashboardVariable] | None = None

    widgets: list[DashboardWidget] | None = None
