# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_origin import AccessOrigin
    from .access_through import AccessThrough
    from .group_ref import GroupRef
    from .principal_ref import PrincipalRef
    from .role_ref import RoleRef


@dataclasses.dataclass(kw_only=True)
class AccessLine(BaseModel):
    """One source of a principal's access."""

    can_relinquish: bool
    """The caller can give this access back (a request wrote it and they hold it)."""

    can_renew: bool
    """The caller can ask for more time on this access."""

    origin: AccessOrigin

    principal: PrincipalRef

    through: AccessThrough

    created_at: datetime | None = None

    expires_at: datetime | None = None
    """When the access ends; `None` lasts until revoked."""

    grant_id: UUID | None = None
    """The grant row; `None` for an organization role, which is not a grant."""

    group: GroupRef | None = None

    permission_key: str | None = None
    """The permission key, for a direct grant."""

    resource_uuid: UUID | None = None
    """The resource a grant is pinned to."""

    role: RoleRef | None = None

    scope_path: str | None = None
    """`None` is organization-wide."""
