# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TrafficPoint(BaseModel):
    """One point of a series. `value: null` is a gap: no sample, which is not zero."""

    at: datetime

    value: float | None = None
