# this file is @generated
import typing as t

from ..serialization import StrEnum


class ChartType(StrEnum):
    """Bounded chart vocabulary, kept close to Vega-Lite mark semantics so the
    renderer can be swapped without respecifying every dashboard."""

    BAR = "bar"
    LINE = "line"
    AREA = "area"
    PIE = "pie"
    SCATTER = "scatter"
    TABLE = "table"
    STAT = "stat"
    TEXT = "text"
    COMBO = "combo"


ChartTypeLiteral: t.TypeAlias = t.Literal[
    "bar", "line", "area", "pie", "scatter", "table", "stat", "text", "combo"
]
"""The values of :class:`ChartType`, which arguments take as plain strings too."""
