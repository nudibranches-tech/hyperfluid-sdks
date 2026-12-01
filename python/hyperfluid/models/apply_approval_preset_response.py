# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_response import AccessRequestResponse
    from .approval_rule_key import ApprovalRuleKey


@dataclasses.dataclass(kw_only=True)
class ApplyApprovalPresetResponse(BaseModel):
    """The `ApplyApprovalPresetResponse` object."""

    requests: list[AccessRequestResponse]
    """One `approval_rule_change` request per rule whose count differs from the preset."""

    unchanged: list[ApprovalRuleKey]
    """The rules already at the preset's count."""
