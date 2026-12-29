# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .egress_rule_dto import EgressRuleDto, EgressRuleDtoParam


@dataclasses.dataclass(kw_only=True)
class OrganizationEgressEntryDto(BaseModel):
    """The `OrganizationEgressEntryDto` object."""

    applied: bool | None | Unset = UNSET
    """Absent keeps the stored flag of the same entry (a new entry: available)."""

    expires_at: str | None | Unset = UNSET
    """RFC 3339, in the future: the entry stops opening anything then."""

    platform_rule: str | None | Unset = UNSET
    """A platform rule taken by reference (all its rules)."""

    rule: EgressRuleDto | EgressRuleDtoParam | None | Unset = UNSET


class OrganizationEgressEntryDtoParam(t.TypedDict, total=False):
    """The JSON of :class:`OrganizationEgressEntryDto` as a dict, keyed by its JSON names: methods take either."""

    applied: bool | None
    """Absent keeps the stored flag of the same entry (a new entry: available)."""

    expires_at: str | None
    """RFC 3339, in the future: the entry stops opening anything then."""

    platform_rule: str | None
    """A platform rule taken by reference (all its rules)."""

    rule: EgressRuleDto | EgressRuleDtoParam | None
