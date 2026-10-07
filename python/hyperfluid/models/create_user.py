# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateUser(BaseModel):
    """The `CreateUser` object."""

    email: str

    first_name: str

    last_name: str

    oauth_id: UUID

    organization_id: UUID | None | Unset = UNSET
