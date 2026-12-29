# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .egress_rule_dto import EgressRuleDto, EgressRuleDtoParam


@dataclasses.dataclass(kw_only=True)
class CreateEgressListRequest(BaseModel):
    """The `CreateEgressListRequest` object."""

    rules: t.Sequence[EgressRuleDto | EgressRuleDtoParam]

    accept: bool | None | Unset = UNSET
    """Accept, in the same call, every item the platform offers (needs `organization_egress:review`)."""

    created_with_kind: str | None | Unset = UNSET
    """The kind of the resource the list is created with: the
    list is deleted with it unless something else attaches it."""

    created_with_name: str | None | Unset = UNSET

    description: str | None | Unset = UNSET

    display_name: str | None | Unset = UNSET

    inherit: bool | None | Unset = UNSET
    """Absent = off."""

    name: str | None | Unset = UNSET
    """A DNS-1123 label of at most 50 characters; derived from `display_name` when absent."""


class _CreateEgressListRequestParamRequired(t.TypedDict):
    rules: t.Sequence[EgressRuleDto | EgressRuleDtoParam]


class CreateEgressListRequestParam(_CreateEgressListRequestParamRequired, total=False):
    """The JSON of :class:`CreateEgressListRequest` as a dict, keyed by its JSON names: methods take either."""

    accept: bool | None
    """Accept, in the same call, every item the platform offers (needs `organization_egress:review`)."""

    created_with_kind: str | None
    """The kind of the resource the list is created with: the
    list is deleted with it unless something else attaches it."""

    created_with_name: str | None

    description: str | None

    display_name: str | None

    inherit: bool | None
    """Absent = off."""

    name: str | None
    """A DNS-1123 label of at most 50 characters; derived from `display_name` when absent."""
