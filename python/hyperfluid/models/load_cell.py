# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LoadCell(BaseModel):
    """Typical load of a model for one hour of the week, in platform local time."""

    busy_load: float
    """90th percentile of the same ratio: how busy the busy days get."""

    hour: int
    """0..=23."""

    samples: int
    """Hourly samples behind the cell."""

    typical_load: float
    """Median of in-flight / capacity over the window, 0 = idle, 1 = full."""

    weekday: int
    """0 = Monday ... 6 = Sunday."""
