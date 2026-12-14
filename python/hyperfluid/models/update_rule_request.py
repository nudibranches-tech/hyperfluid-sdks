# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approver import Approver, ApproverParam
    from .ygg_rule_condition import YggRuleCondition, YggRuleConditionParam


@dataclasses.dataclass(kw_only=True)
class UpdateRuleRequest(BaseModel):
    """A rule's new content, with the version the editor saw: a rule saved since is a conflict."""

    approver: Approver | ApproverParam

    reason: str

    when: YggRuleCondition | YggRuleConditionParam

    version: int

    enabled: bool | None = None


class _UpdateRuleRequestParamRequired(t.TypedDict):
    approver: Approver | ApproverParam

    reason: str

    when: YggRuleCondition | YggRuleConditionParam

    version: int


class UpdateRuleRequestParam(_UpdateRuleRequestParamRequired, total=False):
    """The JSON of :class:`UpdateRuleRequest` as a dict, keyed by its JSON names: methods take either."""

    enabled: bool
