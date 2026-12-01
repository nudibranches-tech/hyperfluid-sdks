# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approval_rule_changed_log import ApprovalRuleChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventApprovalRuleChangedVariant(BaseModel):
    """An organization's approver count for a rule key changed, through an approved `approval_rule_change` request."""

    data: ApprovalRuleChangedLog

    type: t.Literal["approval_rule_changed"] = "approval_rule_changed"
