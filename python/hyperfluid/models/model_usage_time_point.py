# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ModelUsageTimePoint(BaseModel):
    """One point of the consumption-over-time series, for a single model.

    `ts` is the bucket timestamp (unix secs): the bucket start for History, the
    step end for Realtime. The bucket width is in the `x-usage-step-seconds`
    response header. A bucket carries one point per model that
    saw traffic, so the chart can draw a series per model; a model with no usage
    in a bucket is simply absent from it."""

    input_tokens: int

    model: str

    output_tokens: int

    ts: int
