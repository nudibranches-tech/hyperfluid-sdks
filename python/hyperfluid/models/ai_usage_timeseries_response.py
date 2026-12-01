# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_usage_series import AiUsageSeries
    from .usage_source import UsageSource


@dataclasses.dataclass(kw_only=True)
class AiUsageTimeseriesResponse(BaseModel):
    """The `AiUsageTimeseriesResponse` object."""

    series: list[AiUsageSeries]

    source: UsageSource

    step_seconds: int
