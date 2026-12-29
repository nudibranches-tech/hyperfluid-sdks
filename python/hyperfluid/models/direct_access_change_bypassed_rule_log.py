# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DirectAccessChangeBypassedRuleLog(BaseModel):
    """Access was granted directly, without a request, where the organization's
    rule for it requires two approvers. The change stands; this is the record
    that the rule was stepped around."""

    organization_id: UUID

    required_approvals: int

    rule_key: str

    target_principal_id: UUID

    target_principal_type: str

    actor_user_id: UUID | None = None
    """`users.id` of the person who made the change; absent for a service account."""

    grant_id: UUID | None = None

    permission_id: UUID | None = None

    role_id: UUID | None = None

    rule_unsatisfiable: bool | None = None
    """The change passed because no request for it could ever be decided: the
    organization had too few eligible approvers besides the actor. Absent when the organization lets such
    changes through and reports them (`allow_and_report`)."""

    scope_path: str | None = None
