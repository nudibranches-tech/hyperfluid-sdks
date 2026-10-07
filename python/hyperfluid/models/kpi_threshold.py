# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KpiThreshold(BaseModel):
    """A colored KPI threshold (issue #2959): when the stat value crosses `at`,
    render it in `color`."""

    at: float

    color: str
    """"success" | "warning" | "danger"."""
