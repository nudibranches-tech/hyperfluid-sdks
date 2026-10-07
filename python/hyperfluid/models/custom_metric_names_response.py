# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CustomMetricNamesResponse(BaseModel):
    """Metric names an app exposes on its own `spec.metrics` endpoint."""

    names: list[str]
    """Names with at least one sample in the range, sorted."""

    range: str

    resource_id: str
