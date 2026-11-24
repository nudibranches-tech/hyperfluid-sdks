# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamVerdictCounts(BaseModel):
    """The `RedTeamVerdictCounts` object."""

    confirmed: int

    needs_validation: int

    rejected: int
