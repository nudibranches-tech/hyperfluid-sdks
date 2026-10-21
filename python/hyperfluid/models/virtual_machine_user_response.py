# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VirtualMachineUserResponse(BaseModel):
    """The `VirtualMachineUserResponse` object."""

    created_at: datetime

    has_password: bool
    """The user has a generated password (readable through its credentials)."""

    id: UUID

    organization_id: UUID

    slug: str

    tags: list[str]

    updated_at: datetime

    username: str

    virtual_machine_id: UUID

    conditions: t.Any = None

    phase: str | None = None

    ssh_key_secret_name: str | None = None
    """Secret-manager name of the SSH public key authorized on the account."""
