# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TransferDashboardRequest(BaseModel):
    """The `TransferDashboardRequest` object."""

    new_owner_id: UUID
    """OIDC user id of the new owner."""
