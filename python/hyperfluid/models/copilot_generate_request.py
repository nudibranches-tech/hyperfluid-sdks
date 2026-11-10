# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .copilot_repair_context import CopilotRepairContext, CopilotRepairContextParam
    from .copilot_turn import CopilotTurn, CopilotTurnParam
    from .dashboard_widget import DashboardWidget, DashboardWidgetParam


@dataclasses.dataclass(kw_only=True)
class CopilotGenerateRequest(BaseModel):
    """The `CopilotGenerateRequest` object."""

    data_dock_id: UUID
    """Data Dock whose schema grounds the generation."""

    current_widget: DashboardWidget | DashboardWidgetParam | None | Unset = UNSET

    existing_widget_titles: list[str] | None = None
    """Titles of widgets already on the dashboard, so the copilot avoids
    duplicates and builds complementary ones (issue #2955)."""

    history: t.Sequence[CopilotTurn | CopilotTurnParam] | None = None
    """Prior conversation turns for context (issue #2955). Bounded server-side."""

    model: str | None | Unset = UNSET
    """Model override; defaults to the platform's generation model."""

    prompt: str | None = None
    """The user's natural-language ask ("bed occupancy by service, monthly").
    May be empty when `repair` drives the request."""

    repair: CopilotRepairContext | CopilotRepairContextParam | None | Unset = UNSET


class _CopilotGenerateRequestParamRequired(t.TypedDict):
    data_dock_id: UUID
    """Data Dock whose schema grounds the generation."""


class CopilotGenerateRequestParam(_CopilotGenerateRequestParamRequired, total=False):
    """The JSON of :class:`CopilotGenerateRequest` as a dict, keyed by its JSON names: methods take either."""

    current_widget: DashboardWidget | DashboardWidgetParam | None

    existing_widget_titles: list[str]
    """Titles of widgets already on the dashboard, so the copilot avoids
    duplicates and builds complementary ones (issue #2955)."""

    history: t.Sequence[CopilotTurn | CopilotTurnParam]
    """Prior conversation turns for context (issue #2955). Bounded server-side."""

    model: str | None
    """Model override; defaults to the platform's generation model."""

    prompt: str
    """The user's natural-language ask ("bed occupancy by service, monthly").
    May be empty when `repair` drives the request."""

    repair: CopilotRepairContext | CopilotRepairContextParam | None
