# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamSeverityCounts(BaseModel):
    """The `RedTeamSeverityCounts` object."""

    critical: int

    high: int

    informational: int

    low: int

    medium: int
