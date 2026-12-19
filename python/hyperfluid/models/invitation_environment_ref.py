# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InvitationEnvironmentRef(BaseModel):
    """The environment of an assignment, with what the editor needs to show it."""

    id: UUID

    name: str

    slug: str
