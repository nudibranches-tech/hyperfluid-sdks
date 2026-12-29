# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_rule_dto import EgressRuleDto, EgressRuleDtoParam


@dataclasses.dataclass(kw_only=True)
class HarborEgressEntryDto(BaseModel):
    """The `HarborEgressEntryDto` object."""

    rule: EgressRuleDto

    applied: bool | None = None


class _HarborEgressEntryDtoParamRequired(t.TypedDict):
    rule: EgressRuleDto | EgressRuleDtoParam


class HarborEgressEntryDtoParam(_HarborEgressEntryDtoParamRequired, total=False):
    """The JSON of :class:`HarborEgressEntryDto` as a dict, keyed by its JSON names: methods take either."""

    applied: bool | None
