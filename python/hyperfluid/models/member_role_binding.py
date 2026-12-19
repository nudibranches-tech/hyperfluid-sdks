# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .member_role_group import MemberRoleGroup
    from .member_role_scope import MemberRoleScope


@dataclasses.dataclass(kw_only=True)
class MemberRoleBinding(BaseModel):
    """One role binding of a member of an organization."""

    role_id: UUID

    role_is_system: bool

    role_name: str

    scope: MemberRoleScope

    source: str
    """`user_role` (an organization-wide role, with its mirror grant),
    `role_binding` (a role bound to the user at a scope) or
    `group_role_binding` (a role bound to a group the user belongs to)."""

    created_at: datetime | None = None

    created_by: str | None = None
    """Who wrote it: `user:<id>`, `service_account:<id>`, `request:<id>` or
    `system`; `None` when unknown."""

    expires_at: datetime | None = None
    """When the binding ends; `None` lasts until revoked."""

    grant_id: UUID | None = None
    """The grant row; `None` for a `user_roles` membership that has no grant."""

    group: MemberRoleGroup | None = None

    invitation_id: UUID | None = None
    """The invitation that gave the binding, when one did."""
