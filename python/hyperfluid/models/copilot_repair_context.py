# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .dashboard_widget import DashboardWidget


@dataclasses.dataclass(kw_only=True)
class CopilotRepairContext(BaseModel):
    """The `CopilotRepairContext` object."""

    error: str
    """The execution error surfaced by Bifrost/Trino."""

    widget: DashboardWidget
