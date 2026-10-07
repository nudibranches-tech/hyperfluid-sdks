# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MetricPointDto(BaseModel):
    """The `MetricPointDto` object."""

    ts: int

    value: float | None = None
