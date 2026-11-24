# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamRunProgressResponse(BaseModel):
    """Live progress, read from the CR's status while the run is active."""

    agents_spent: int

    skill_phase: int
    """0 to 6, informational."""
