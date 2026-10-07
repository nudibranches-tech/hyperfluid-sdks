# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Group(BaseModel):
    """A named, org-scoped collection of principals. Binding an access level to a
    group (a [`Grant`] with `principal_type = "group"` and `principal_id` = this
    id) applies that access to every member, resolved through the OPA projection."""

    id: UUID

    member_count: int
    """Number of principals (users + service accounts) in the group. Computed by
    every group-returning query via a correlated count, so it is always
    populated — a query that omits it fails loudly in `FromRow` rather than
    silently reporting 0."""

    name: str

    organization_id: UUID

    description: str | None = None
