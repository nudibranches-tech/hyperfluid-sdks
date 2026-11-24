# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_repository_registered_log import RedTeamRepositoryRegisteredLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventRedTeamRepositoryRegisteredVariant(BaseModel):
    """A repository was registered for Red Team audits (ADR-0066), with the
    registrant's attestation that the organization may audit it. Ids and
    the tracked ref only."""

    data: RedTeamRepositoryRegisteredLog

    type: t.Literal["red_team_repository_registered"] = "red_team_repository_registered"
