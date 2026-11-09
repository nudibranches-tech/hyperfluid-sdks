# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .role import Role


@dataclasses.dataclass(kw_only=True)
class ListRolesResponseData(BaseModel):
    """The `ListRolesResponseData` object."""

    roles: list[Role]
