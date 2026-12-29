# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .egress_rule_dto import EgressRuleDto, EgressRuleDtoParam


@dataclasses.dataclass(kw_only=True)
class UpdateEgressListRequest(BaseModel):
    """The `UpdateEgressListRequest` object."""

    rules: t.Sequence[EgressRuleDto | EgressRuleDtoParam]

    accept: bool | None | Unset = UNSET

    description: str | None | Unset = UNSET

    display_name: str | None | Unset = UNSET

    inherit: bool | None | Unset = UNSET

    resource_version: str | None | Unset = UNSET
    """The `resource_version` of the list as read. When given and the list
    changed since, nothing is written: 409 `concurrent_write`. Absent,
    the replacement wins."""


class _UpdateEgressListRequestParamRequired(t.TypedDict):
    rules: t.Sequence[EgressRuleDto | EgressRuleDtoParam]


class UpdateEgressListRequestParam(_UpdateEgressListRequestParamRequired, total=False):
    """The JSON of :class:`UpdateEgressListRequest` as a dict, keyed by its JSON names: methods take either."""

    accept: bool | None

    description: str | None

    display_name: str | None

    inherit: bool | None

    resource_version: str | None
    """The `resource_version` of the list as read. When given and the list
    changed since, nothing is written: 409 `concurrent_write`. Absent,
    the replacement wins."""
