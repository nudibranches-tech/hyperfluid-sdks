# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .role import Role
    from .scoped_role_summary import ScopedRoleSummary


@dataclasses.dataclass(kw_only=True)
class UserWithRoles(BaseModel):
    """The `UserWithRoles` object."""

    created_at: datetime

    email: str

    first_name: str

    id: UUID

    last_name: str

    group_count: int
    """Groups of the organization the member belongs to. A member with no role, no scoped
    role and no group has no access."""

    group_names: list[str]
    """The names of those groups, sorted."""

    roles: list[Role]
    """The member's organization-wide roles."""

    scoped_roles: list[ScopedRoleSummary]
    """The roles the member holds on environments only: each with how many environments it
    applies to and the first three by name."""
