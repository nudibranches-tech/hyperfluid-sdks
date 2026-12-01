# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ApprovalRuleChangedLog(BaseModel):
    """An organization's approver count for one rule key changed."""

    organization_id: UUID

    previous_required_approvals: int

    request_id: UUID
    """The `approval_rule_change` request that carried the change."""

    required_approvals: int

    rule_key: str
