# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approval_rule_key import ApprovalRuleKey
    from .risk_tag import RiskTag


@dataclasses.dataclass(kw_only=True)
class RuleSummary(BaseModel):
    """The `RuleSummary` object."""

    required_now: int
    """Approvers needed today: the stricter of the count taken when the request
    was opened and the organization's rule now."""

    rule_key: ApprovalRuleKey

    sensitive_reasons: list[RiskTag]
    """Why the request counts as sensitive."""

    other_eligible: int | None = None
    """Members other than the viewer, and than the requester, who could also
    decide: 0, 1, 2, or 3 for "3 or more". Absent for a requester who
    cannot read the environment."""

    platform_floor: int | None = None
    """The platform's floor for the rule, when it has one."""
