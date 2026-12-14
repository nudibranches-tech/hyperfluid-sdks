# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunLimitsView(BaseModel):
    """The limits a working run is judged on, as they stand now (a catalog's settings, else the
    platform's defaults)."""

    ceiling_minutes: int
    """The run fails at this age whatever it does."""

    idle_minutes: int
    """The run fails when nothing happens in its session tree for this long."""

    ceiling_at: datetime | None = None
    """When the ceiling ends the run: its Builder stage began, plus the ceiling. Absent before the
    assistant writes code (a workstation still starting is judged on its own start time)."""
