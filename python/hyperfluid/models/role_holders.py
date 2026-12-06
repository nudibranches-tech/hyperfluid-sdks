# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RoleHolders(BaseModel):
    """Who holds a role, by kind."""

    groups: int

    service_accounts: int

    users: int

    via_requests: int
    """Holders that got the role through an approved access request."""
