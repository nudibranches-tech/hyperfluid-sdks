# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .role import Role


@dataclasses.dataclass(kw_only=True)
class UserWithRoles(BaseModel):
    """The `UserWithRoles` object."""

    created_at: datetime

    email: str

    first_name: str

    id: UUID

    last_name: str

    roles: list[Role]
