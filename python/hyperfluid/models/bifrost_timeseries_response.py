# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bifrost_timeseries_point_dto import BifrostTimeseriesPointDto
    from .timeseries_metric import TimeseriesMetric


@dataclasses.dataclass(kw_only=True)
class BifrostTimeseriesResponse(BaseModel):
    """The `BifrostTimeseriesResponse` object."""

    bucket_seconds: int
    """Seconds one point covers: each `ts` is the start of a bucket this long."""

    end: int

    metric: TimeseriesMetric

    points: list[BifrostTimeseriesPointDto]

    range: str
    """The preset read (`1h`…), or `custom` for an explicit `from`/`to`."""

    start: int
