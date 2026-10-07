# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .role import Role
    from .user import User


@dataclasses.dataclass(kw_only=True)
class UserWithRoles(BaseModel):
    """The `UserWithRoles` object."""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("user",)

    user: User

    roles: list[Role]
