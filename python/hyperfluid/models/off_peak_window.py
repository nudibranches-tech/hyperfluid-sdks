# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OffPeakWindow(BaseModel):
    """One off-peak window."""

    start: datetime

    end: datetime | None = None
    """Absent for a window that lasts beyond the look-ahead."""
