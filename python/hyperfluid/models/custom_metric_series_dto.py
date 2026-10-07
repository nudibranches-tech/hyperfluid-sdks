# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .metric_point_dto import MetricPointDto


@dataclasses.dataclass(kw_only=True)
class CustomMetricSeriesDto(BaseModel):
    """One series of a custom-metrics query: a panel series (`label` + `points`)
    plus the labels the store returned, for the legend."""

    label: str
    """Legend text, without the platform's own scope labels."""

    labels: dict[str, str]
    """Every label of the series (`__name__` included when present)."""

    points: list[MetricPointDto]
