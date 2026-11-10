# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .dashboard_status import DashboardStatus, DashboardStatusLiteral
    from .dashboard_variable import DashboardVariable, DashboardVariableParam
    from .dashboard_widget import DashboardWidget, DashboardWidgetParam


@dataclasses.dataclass(kw_only=True)
class UpdateDashboardRequest(BaseModel):
    """The `UpdateDashboardRequest` object."""

    container_app_id: UUID | None | Unset = UNSET
    """Attach the dashboard to a Container App (issue #4727). Omit to leave
    unchanged; like the refresh interval, it cannot be cleared through this
    request."""

    description: str | None | Unset = UNSET

    name: str | None | Unset = UNSET

    refresh_interval_seconds: int | None | Unset = UNSET
    """Set to `Some(None)` semantics via a sentinel is avoided — send the new
    interval, or omit to leave unchanged (issue #2958)."""

    status: DashboardStatus | DashboardStatusLiteral | None | Unset = UNSET

    variables: t.Sequence[DashboardVariable | DashboardVariableParam] | None | Unset = (
        UNSET
    )
    """Full replacement of the variable list when present (issue #2948)."""

    widgets: t.Sequence[DashboardWidget | DashboardWidgetParam] | None | Unset = UNSET
    """Full replacement of the widget list when present (the spec is one
    document; partial widget patches are a client-side concern)."""


class UpdateDashboardRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateDashboardRequest` as a dict, keyed by its JSON names: methods take either."""

    container_app_id: UUID | None
    """Attach the dashboard to a Container App (issue #4727). Omit to leave
    unchanged; like the refresh interval, it cannot be cleared through this
    request."""

    description: str | None

    name: str | None

    refresh_interval_seconds: int | None
    """Set to `Some(None)` semantics via a sentinel is avoided — send the new
    interval, or omit to leave unchanged (issue #2958)."""

    status: DashboardStatus | DashboardStatusLiteral | None

    variables: t.Sequence[DashboardVariable | DashboardVariableParam] | None
    """Full replacement of the variable list when present (issue #2948)."""

    widgets: t.Sequence[DashboardWidget | DashboardWidgetParam] | None
    """Full replacement of the widget list when present (the spec is one
    document; partial widget patches are a client-side concern)."""
