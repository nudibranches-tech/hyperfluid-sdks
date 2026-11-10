# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .verdict_evidence import VerdictEvidence
    from .verdict_rule import VerdictRule


@dataclasses.dataclass(kw_only=True)
class AgentVerdictDto(BaseModel):
    """A data-access verdict on an AI agent's service account. While `active`, the
    account reads nothing on any data dock."""

    active: bool

    created_at: datetime

    evidence: VerdictEvidence

    id: UUID

    organization_id: UUID

    rule: VerdictRule

    service_account_id: UUID

    lift_reason: str | None = None

    lifted_at: datetime | None = None

    lifted_by: str | None = None
    """The Keycloak subject of the human who lifted it."""

    lifted_by_name: str | None = None
    """The name of the human who lifted it, when it can be resolved."""

    service_account_name: str | None = None
    """The account's name, when it can be resolved."""
