# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .alert_level import AlertLevel, AlertLevelLiteral
    from .cve_action import CveAction, CveActionLiteral
    from .policy_mode import PolicyMode, PolicyModeLiteral
    from .rule_conditions import RuleConditions, RuleConditionsParam


@dataclasses.dataclass(kw_only=True)
class CveRuleInput(BaseModel):
    """The writable part of a rule (create and replace)."""

    actions: t.Sequence[CveAction | CveActionLiteral]

    conditions: RuleConditions | RuleConditionsParam

    mode: PolicyMode | PolicyModeLiteral

    name: str

    alert_level: AlertLevel | AlertLevelLiteral | None = None

    description: str | None | Unset = UNSET

    enabled: bool | None = None

    grace_minutes: int | None = None

    workload_kinds: list[str] | None = None


class _CveRuleInputParamRequired(t.TypedDict):
    actions: t.Sequence[CveAction | CveActionLiteral]

    conditions: RuleConditions | RuleConditionsParam

    mode: PolicyMode | PolicyModeLiteral

    name: str


class CveRuleInputParam(_CveRuleInputParamRequired, total=False):
    """The JSON of :class:`CveRuleInput` as a dict, keyed by its JSON names: methods take either."""

    alert_level: AlertLevel | AlertLevelLiteral

    description: str | None

    enabled: bool

    grace_minutes: int

    workload_kinds: list[str]
