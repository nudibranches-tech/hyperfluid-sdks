# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamCoverageCounts(BaseModel):
    """The `RedTeamCoverageCounts` object."""

    blocked: int

    candidate: int

    covered: int

    deferred: int

    in_progress: int

    not_applicable: int

    out_of_scope: int

    planned: int
