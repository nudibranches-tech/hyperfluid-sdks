# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approver import Approver
    from .ygg_rule_condition import YggRuleCondition


@dataclasses.dataclass(kw_only=True)
class RuleSnapshot(BaseModel):
    """A rule as one history row keeps it."""

    approver: Approver

    enabled: bool

    reason: str

    version: int

    when: YggRuleCondition
