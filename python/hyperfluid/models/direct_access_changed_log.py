# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DirectAccessChangedLog(BaseModel):
    """Access was changed outside an access request:
    one record per change, whether or not it stepped around a two-approver rule
    (`DirectAccessChangeBypassedRuleLog` says that). Grants, revocations, role
    bindings, group members, role edits, invitation roles, attribute writes and
    guardrail removals all land here, so a change made without a request leaves
    the same kind of evidence as one made with it."""

    change: str
    """What changed: `grant`, `revoke`, `role_bind`, `role_unbind`, `member_add`,
    `member_remove`, `org_member_remove`, `role_widen`, `role_narrow`,
    `org_role_assign`, `invitation_role`, `deny_lifted`, `attribute_set` or
    `guardrail_removed`."""

    organization_id: UUID

    actor: str | None = None
    """`user:<id>` or `service_account:<id>`; absent for a change of the platform."""

    attribute_key: str | None = None
    """For `attribute_set`: the attribute that was written, or `*` for a whole set."""

    effect: str | None = None
    """`allow` or `deny`."""

    expires_at: datetime | None = None

    grant_id: UUID | None = None

    group_id: UUID | None = None

    permission_id: UUID | None = None

    reason: str | None = None

    role_id: UUID | None = None

    rule_unsatisfiable: bool | None = None
    """The change passed a two-approver rule nobody could satisfy."""

    scope_path: str | None = None

    target_principal_id: UUID | None = None

    target_principal_type: str | None = None
