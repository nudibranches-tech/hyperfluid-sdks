# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_finding_response import RedTeamFindingResponse
    from .red_team_identity_response import RedTeamIdentityResponse


@dataclasses.dataclass(kw_only=True)
class RedTeamIdentityDetailResponse(BaseModel):
    """The `RedTeamIdentityDetailResponse` object."""

    identity: RedTeamIdentityResponse

    occurrences: list[RedTeamFindingResponse]
    """The identity's record in every tracked run that reported it, newest
    first."""
