# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateInvitationRequest(BaseModel):
    """The `CreateInvitationRequest` object."""

    email: str

    role_id: UUID | None | Unset = UNSET
