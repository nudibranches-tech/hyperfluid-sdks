# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .acknowledgement import Acknowledgement
    from .approval_rule_key import ApprovalRuleKey
    from .direct_change_text import DirectChangeText
    from .group_ref import GroupRef
    from .principal_ref import PrincipalRef
    from .role_ref import RoleRef


@dataclasses.dataclass(kw_only=True)
class DirectAccessChangeResponse(BaseModel):
    """One change of access made outside a request."""

    actor_unknown: bool

    change: str
    """`grant`, `revoke`, `role_bind`, `role_unbind`, `member_add`,
    `member_remove`, `org_member_remove`, `role_widen`, `role_narrow`,
    `org_role_assign`, `invitation_role`, `deny_lifted`, `attribute_set` or
    `guardrail_removed`."""

    created_at: datetime

    id: UUID

    untrusted_text: DirectChangeText

    acknowledgement: Acknowledgement | None = None

    actor: PrincipalRef | None = None

    attribute_key: str | None = None

    bypassed_rule: ApprovalRuleKey | None = None

    effect: str | None = None
    """`allow` or `deny`."""

    expires_at: datetime | None = None

    group: GroupRef | None = None

    permission_key: str | None = None

    role: RoleRef | None = None

    scope_path: str | None = None

    target: PrincipalRef | None = None
