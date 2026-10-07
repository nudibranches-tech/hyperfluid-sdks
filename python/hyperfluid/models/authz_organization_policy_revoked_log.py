# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AuthzOrganizationPolicyRevokedLog(BaseModel):
    """Audit payload for a guardrail removed by cascade-GC on resource delete.
    One entry is written per removed guardrail."""

    action: str
    """The removed guardrail's action pattern (e.g. `secret:*` or `*`)."""

    policy_id: UUID
    """Id of the removed guardrail."""

    resource_pattern: str
    """The removed guardrail's resource-id pattern (e.g. `team-a/*`)."""

    triggering_resource_path: str
    """Canonical path of the deleted resource (e.g. `team-a` or `team-a/sales-db`)."""

    triggering_resource_type: str
    """Resource family whose deletion triggered the cascade (e.g. `harbor`)."""
