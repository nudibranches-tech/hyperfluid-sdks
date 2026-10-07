# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .copilot_repair_context import CopilotRepairContext
    from .copilot_turn import CopilotTurn
    from .dashboard_widget import DashboardWidget


@dataclasses.dataclass(kw_only=True)
class CopilotGenerateRequest(BaseModel):
    """The `CopilotGenerateRequest` object."""

    data_dock_id: UUID
    """Data Dock whose schema grounds the generation."""

    current_widget: DashboardWidget | None | Unset = UNSET

    existing_widget_titles: list[str] | None = None
    """Titles of widgets already on the dashboard, so the copilot avoids
    duplicates and builds complementary ones (issue #2955)."""

    history: list[CopilotTurn] | None = None
    """Prior conversation turns for context (issue #2955). Bounded server-side."""

    model: str | None | Unset = UNSET
    """Model override; defaults to the platform's generation model."""

    prompt: str | None = None
    """The user's natural-language ask ("bed occupancy by service, monthly").
    May be empty when `repair` drives the request."""

    repair: CopilotRepairContext | None | Unset = UNSET
