# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .kpi_threshold import KpiThreshold
    from .value_format import ValueFormat


@dataclasses.dataclass(kw_only=True)
class ChartOptions(BaseModel):
    """The `ChartOptions` object."""

    format: ValueFormat | None | Unset = UNSET

    legend: bool | None | Unset = UNSET
    """Show the legend (default true when there is more than one series)."""

    stacked: bool | None | Unset = UNSET
    """Stack the y series instead of grouping them."""

    target: float | None | Unset = UNSET
    """Target line drawn on cartesian charts (issue #2959)."""

    text: str | None | Unset = UNSET
    """Markdown body for a `text` widget (issue #2959)."""

    thresholds: list[KpiThreshold] | None = None
    """KPI thresholds for a `stat` widget, ascending by `at` (issue #2959)."""

    unit: str | None | Unset = UNSET
    """Unit suffix rendered next to values (e.g. "€", "ms", "%")."""

    x_is_time: bool | None | Unset = UNSET
    """Treat the x column as time (temporal axis formatting)."""
