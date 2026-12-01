# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approval_rule_key import ApprovalRuleKey, ApprovalRuleKeyLiteral


@dataclasses.dataclass(kw_only=True)
class ApprovalRuleChangeRequest(BaseModel):
    """The `ApprovalRuleChangeRequest` object."""

    key: ApprovalRuleKey

    required_approvals: int
    """The new number of approvers, 1 or 2."""


class ApprovalRuleChangeRequestParam(t.TypedDict):
    """The JSON of :class:`ApprovalRuleChangeRequest` as a dict, keyed by its JSON names: methods take either."""

    key: ApprovalRuleKey | ApprovalRuleKeyLiteral

    required_approvals: int
    """The new number of approvers, 1 or 2."""
