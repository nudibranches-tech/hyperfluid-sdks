# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .custom_metric_series_dto import CustomMetricSeriesDto


@dataclasses.dataclass(kw_only=True)
class CustomMetricsQueryResponse(BaseModel):
    """The `CustomMetricsQueryResponse` object."""

    end: int

    range: str

    resource_id: str

    series: list[CustomMetricSeriesDto]

    start: int

    step_seconds: int

    truncated: bool
    """`true` when more series matched than the cap and the rest were dropped:
    aggregate (`sum by (…)`) to see them all."""
