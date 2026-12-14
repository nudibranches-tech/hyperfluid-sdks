# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approver import Approver, ApproverParam
    from .ygg_rule_condition import YggRuleCondition, YggRuleConditionParam


@dataclasses.dataclass(kw_only=True)
class RuleDraft(BaseModel):
    """A rule to create, or what an existing rule becomes."""

    approver: Approver | ApproverParam

    reason: str

    when: YggRuleCondition | YggRuleConditionParam

    enabled: bool | None = None


class _RuleDraftParamRequired(t.TypedDict):
    approver: Approver | ApproverParam

    reason: str

    when: YggRuleCondition | YggRuleConditionParam


class RuleDraftParam(_RuleDraftParamRequired, total=False):
    """The JSON of :class:`RuleDraft` as a dict, keyed by its JSON names: methods take either."""

    enabled: bool
