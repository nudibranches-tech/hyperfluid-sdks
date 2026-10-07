# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .metric_point_dto import MetricPointDto


@dataclasses.dataclass(kw_only=True)
class MetricSeriesDto(BaseModel):
    """The `MetricSeriesDto` object."""

    label: str

    points: list[MetricPointDto]
