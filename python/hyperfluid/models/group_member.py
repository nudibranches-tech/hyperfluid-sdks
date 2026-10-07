# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GroupMember(BaseModel):
    """One member of a [`Group`]: a polymorphic principal (a user or a service
    account), keyed the same way `grants` keys a principal. Carries the
    principal's human-readable name so the management UI can list members without
    an N+1 lookup."""

    principal_id: UUID

    principal_name: str
    """A user's email or a service account's name (falls back to the id)."""

    principal_type: str
    """`"user"` | `"service_account"`."""
