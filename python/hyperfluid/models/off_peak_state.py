# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OffPeakState(BaseModel):
    """The off-peak calendar as the organization sees it right now."""

    active_now: bool
    """Calls that start now are off-peak."""

    discount_percent: int
    """The platform-wide discount on counted tokens, percent. A model can
    override it (see the availability answer)."""

    enabled: bool
    """A schedule exists and is switched on."""

    current_window_end: datetime | None = None
    """When the current off-peak window ends. Absent when not off-peak or when
    it lasts beyond the look-ahead."""

    next_window_start: datetime | None = None
    """The next window to start after now."""
