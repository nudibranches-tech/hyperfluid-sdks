# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .condition import Condition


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

    requirements: list[Condition] | None = None
    """Conditions that must ALL hold for access; otherwise the guardrail denies.
    Keys include the principal's `role`, RLS attributes, and request context."""
