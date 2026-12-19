# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MemberRoleGroup(BaseModel):
    """The group a role binding comes through."""

    id: UUID

    name: str
