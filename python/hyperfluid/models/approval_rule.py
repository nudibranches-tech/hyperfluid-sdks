# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approval_rule_key import ApprovalRuleKey


@dataclasses.dataclass(kw_only=True)
class ApprovalRule(BaseModel):
    """A rule as an organization sees it."""

    is_default: bool
    """No row is stored for the key: the built-in count applies."""

    key: ApprovalRuleKey

    required_approvals: int
