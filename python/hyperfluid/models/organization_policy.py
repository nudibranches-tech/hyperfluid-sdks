# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .condition import Condition


@dataclasses.dataclass(kw_only=True)
class OrganizationPolicy(BaseModel):
    """An org-global authorization guardrail (the restrictive counterpart to a
    per-principal [`Grant`]). For any request matching `(action, resource)`,
    access is denied unless every requirement holds — evaluated for *all*
    principals, ANDed into the decision after the identity allow/deny pass."""

    action: str
    """Action pattern: exact (`secret:read`) or `<type>:*` wildcard (`secret:*`)."""

    id: UUID

    organization_id: UUID

    requirements: list[Condition]
    """All must hold for access; otherwise the guardrail denies."""

    resource_id: str
    """Resource id pattern within `resource_type` (exact / ancestor folder /
    `*`-suffixed wildcard, e.g. `prod/asia/*`)."""

    resource_type: str

    description: str | None = None

    resource_uuid: UUID | None = None
    """Two-tier key — see `Grant::resource_uuid`. `Some` = attached (the
    bucket-policy analogue, immune to slug-reuse snap-back); `None` = the
    org-global SCP pattern."""
