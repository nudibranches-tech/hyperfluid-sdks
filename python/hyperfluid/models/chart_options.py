# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kpi_threshold import KpiThreshold, KpiThresholdParam
    from .value_format import ValueFormat, ValueFormatLiteral


@dataclasses.dataclass(kw_only=True)
class ChartOptions(BaseModel):
    """The `ChartOptions` object."""

    format: ValueFormat | None = None

    legend: bool | None = None
    """Show the legend (default true when there is more than one series)."""

    stacked: bool | None = None
    """Stack the y series instead of grouping them."""

    target: float | None = None
    """Target line drawn on cartesian charts (issue #2959)."""

    text: str | None = None
    """Markdown body for a `text` widget (issue #2959)."""

    thresholds: list[KpiThreshold] | None = None
    """KPI thresholds for a `stat` widget, ascending by `at` (issue #2959)."""

    unit: str | None = None
    """Unit suffix rendered next to values (e.g. "€", "ms", "%")."""

    x_is_time: bool | None = None
    """Treat the x column as time (temporal axis formatting)."""


class ChartOptionsParam(t.TypedDict, total=False):
    """The JSON of :class:`ChartOptions` as a dict, keyed by its JSON names: methods take either."""

    format: ValueFormat | ValueFormatLiteral | None

    legend: bool | None
    """Show the legend (default true when there is more than one series)."""

    stacked: bool | None
    """Stack the y series instead of grouping them."""

    target: float | None
    """Target line drawn on cartesian charts (issue #2959)."""

    text: str | None
    """Markdown body for a `text` widget (issue #2959)."""

    thresholds: t.Sequence[KpiThreshold | KpiThresholdParam]
    """KPI thresholds for a `stat` widget, ascending by `at` (issue #2959)."""

    unit: str | None
    """Unit suffix rendered next to values (e.g. "€", "ms", "%")."""

    x_is_time: bool | None
    """Treat the x column as time (temporal axis formatting)."""
