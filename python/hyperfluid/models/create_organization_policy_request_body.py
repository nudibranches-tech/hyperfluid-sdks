# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .condition import Condition, ConditionParam


@dataclasses.dataclass(kw_only=True)
class CreateOrganizationPolicyRequestBody(BaseModel):
    """The `CreateOrganizationPolicyRequestBody` object."""

    action: str
    """Action pattern the guardrail governs: exact (`secret:read`) or `<type>:*`
    wildcard (`secret:*`). The resource family is derived from its prefix."""

    resource_id: str
    """Resource id pattern within the family: exact, ancestor folder, or a
    `*`-suffixed wildcard (e.g. `prod/asia/*`)."""

    description: str | None | Unset = UNSET

    requirements: t.Sequence[Condition | ConditionParam] | None = None
    """Conditions that must ALL hold for access; otherwise the guardrail denies.
    Keys include the principal's `role`, RLS attributes, and request context."""


class _CreateOrganizationPolicyRequestBodyParamRequired(t.TypedDict):
    action: str
    """Action pattern the guardrail governs: exact (`secret:read`) or `<type>:*`
    wildcard (`secret:*`). The resource family is derived from its prefix."""

    resource_id: str
    """Resource id pattern within the family: exact, ancestor folder, or a
    `*`-suffixed wildcard (e.g. `prod/asia/*`)."""


class CreateOrganizationPolicyRequestBodyParam(
    _CreateOrganizationPolicyRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateOrganizationPolicyRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    requirements: t.Sequence[Condition | ConditionParam]
    """Conditions that must ALL hold for access; otherwise the guardrail denies.
    Keys include the principal's `role`, RLS attributes, and request context."""
