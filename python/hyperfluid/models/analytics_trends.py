# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .analytics_trend_point import AnalyticsTrendPoint


@dataclasses.dataclass(kw_only=True)
class AnalyticsTrends(BaseModel):
    """The `AnalyticsTrends` object."""

    granularity: str

    points: list[AnalyticsTrendPoint]
