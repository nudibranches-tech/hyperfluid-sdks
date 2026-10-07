# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AddGroupMemberRequestBody(BaseModel):
    """The `AddGroupMemberRequestBody` object."""

    principal_id: UUID

    principal_type: str
    """`user` | `service_account`."""
