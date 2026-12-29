# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .egress_rule_dto import EgressRuleDto, EgressRuleDtoParam


@dataclasses.dataclass(kw_only=True)
class AddEgressItemRequest(BaseModel):
    """The `AddEgressItemRequest` object."""

    rule: EgressRuleDto | EgressRuleDtoParam

    accept: bool | None | Unset = UNSET


class _AddEgressItemRequestParamRequired(t.TypedDict):
    rule: EgressRuleDto | EgressRuleDtoParam


class AddEgressItemRequestParam(_AddEgressItemRequestParamRequired, total=False):
    """The JSON of :class:`AddEgressItemRequest` as a dict, keyed by its JSON names: methods take either."""

    accept: bool | None
