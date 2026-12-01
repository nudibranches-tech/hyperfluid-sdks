# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestEscalatedLog(BaseModel):
    """An access request that a platform decision is needed for (a product, a
    quota, a key limit above the platform ceiling) collected the organization's
    endorsements and went to the platform team."""

    endorsements: int
    """Organization endorsements recorded when it escalated."""

    organization_id: UUID

    request_id: UUID

    required_approvals: int
    """Endorsements the rule asked for."""
