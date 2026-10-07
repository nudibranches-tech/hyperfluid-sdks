# this file is @generated
import typing as t

from ..serialization import StrEnum


class TimeseriesMetric(StrEnum):
    """Which counter `GET .../bifrost/timeseries` buckets over time."""

    QUERIES = "queries"
    ROWS = "rows"
    BYTES = "bytes"


TimeseriesMetricLiteral: t.TypeAlias = t.Literal["queries", "rows", "bytes"]
"""The values of :class:`TimeseriesMetric`, which arguments take as plain strings too."""
