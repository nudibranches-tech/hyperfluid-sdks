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

    legacy_default: bool
    """The count is the one the organization had before two approvers became
    the default for sensitive access, and it never chose it."""

    required_approvals: int
    """What applies: the organization's rule (or the built-in count), raised
    to the platform floor when there is one."""

    platform_floor: int | None = None
    """The fewest approvers the platform team asks of every organization for
    this key; absent when the key has no floor."""
