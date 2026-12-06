# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RegisterPerson(BaseModel):
    """A person as the register records them."""

    account_deleted: bool
    """The account no longer exists: `display` and `email` are the record."""

    display: str
    """The name, as snapshotted when they acted if the account is gone."""

    email: str
    """The address, as snapshotted. Only `request:audit` holders reach the
    register, so it is always shown here."""

    user_id: UUID | None = None
    """`None` once the account was deleted."""
