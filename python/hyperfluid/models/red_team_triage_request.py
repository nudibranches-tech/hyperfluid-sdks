# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .red_team_triage_state import RedTeamTriageState, RedTeamTriageStateLiteral


@dataclasses.dataclass(kw_only=True)
class RedTeamTriageRequest(BaseModel):
    """`PUT /findings/{identity_id}/triage`."""

    state: RedTeamTriageState | RedTeamTriageStateLiteral

    accepted_until: datetime | None | Unset = UNSET
    """Required for `accepted_risk`, and only there: in the future, and at
    most `redTeam.maxRiskAcceptanceDays` away. The finding returns to
    `open` when it passes."""

    reason: str | None | Unset = UNSET
    """Required for `accepted_risk` and `false_positive`; at most 2,000
    characters. Stored scrubbed of credential shapes."""


class _RedTeamTriageRequestParamRequired(t.TypedDict):
    state: RedTeamTriageState | RedTeamTriageStateLiteral


class RedTeamTriageRequestParam(_RedTeamTriageRequestParamRequired, total=False):
    """The JSON of :class:`RedTeamTriageRequest` as a dict, keyed by its JSON names: methods take either."""

    accepted_until: datetime | None
    """Required for `accepted_risk`, and only there: in the future, and at
    most `redTeam.maxRiskAcceptanceDays` away. The finding returns to
    `open` when it passes."""

    reason: str | None
    """Required for `accepted_risk` and `false_positive`; at most 2,000
    characters. Stored scrubbed of credential shapes."""
