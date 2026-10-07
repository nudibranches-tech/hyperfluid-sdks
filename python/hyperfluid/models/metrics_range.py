# this file is @generated
import typing as t

from ..serialization import StrEnum


class MetricsRange(StrEnum):
    """Time range selector for metrics and logs queries."""

    VALUE_5M = "5m"
    VALUE_15M = "15m"
    VALUE_30M = "30m"
    VALUE_1H = "1h"
    VALUE_6H = "6h"
    VALUE_24H = "24h"
    VALUE_7D = "7d"
    VALUE_30D = "30d"


MetricsRangeLiteral: t.TypeAlias = t.Literal[
    "5m", "15m", "30m", "1h", "6h", "24h", "7d", "30d"
]
"""The values of :class:`MetricsRange`, which arguments take as plain strings too."""
