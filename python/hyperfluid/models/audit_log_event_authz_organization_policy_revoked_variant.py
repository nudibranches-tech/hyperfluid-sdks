# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .authz_organization_policy_revoked_log import AuthzOrganizationPolicyRevokedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAuthzOrganizationPolicyRevokedVariant(BaseModel):
    """A guardrail (`organization_policy`) was removed by cascade-GC when its
    resource subtree was deleted. Audited because dropping a deny-unless
    guardrail *widens* access."""

    data: AuthzOrganizationPolicyRevokedLog

    type: t.Literal["authz_organization_policy_revoked"] = (
        "authz_organization_policy_revoked"
    )
