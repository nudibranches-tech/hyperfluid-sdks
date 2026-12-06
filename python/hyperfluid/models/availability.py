# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .availability_state import AvailabilityState
    from .load_cell import LoadCell
    from .off_peak_window import OffPeakWindow
    from .own_usage_cell import OwnUsageCell


@dataclasses.dataclass(kw_only=True)
class Availability(BaseModel):
    """`GET .../sapience/availability` answer."""

    load: list[LoadCell]
    """7 x 24 cells at most; empty on `no_capacity_data`."""

    model: str

    off_peak_discount_percent: int
    """The discount a call to this model earns off-peak, percent (the model's
    own, or the platform's). Zero when the model is switched off."""

    off_peak_windows: list[OffPeakWindow]
    """Off-peak windows of the next 7 days. Empty when the schedule is off."""

    own_usage: list[OwnUsageCell]

    state: AvailabilityState

    time_zone: str

    window_days: int
