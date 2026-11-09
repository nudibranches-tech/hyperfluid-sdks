# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .dashboard_variable import DashboardVariable, DashboardVariableParam
    from .dashboard_widget import DashboardWidget, DashboardWidgetParam


@dataclasses.dataclass(kw_only=True)
class CreateDashboardRequest(BaseModel):
    """The `CreateDashboardRequest` object."""

    name: str

    container_app_id: UUID | None | Unset = UNSET
    """Attach the dashboard to a Container App of the same organization and
    Harbor (issue #4727)."""

    description: str | None | Unset = UNSET

    refresh_interval_seconds: int | None | Unset = UNSET

    variables: t.Sequence[DashboardVariable | DashboardVariableParam] | None = None

    widgets: t.Sequence[DashboardWidget | DashboardWidgetParam] | None = None


class _CreateDashboardRequestParamRequired(t.TypedDict):
    name: str


class CreateDashboardRequestParam(_CreateDashboardRequestParamRequired, total=False):
    """The JSON of :class:`CreateDashboardRequest` as a dict, keyed by its JSON names: methods take either."""

    container_app_id: UUID | None
    """Attach the dashboard to a Container App of the same organization and
    Harbor (issue #4727)."""

    description: str | None

    refresh_interval_seconds: int | None

    variables: t.Sequence[DashboardVariable | DashboardVariableParam]

    widgets: t.Sequence[DashboardWidget | DashboardWidgetParam]
