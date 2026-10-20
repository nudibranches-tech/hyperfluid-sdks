# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateVirtualMachineUserCrdRequestBody(BaseModel):
    """The `CreateVirtualMachineUserCrdRequestBody` object."""

    username: str
    """Guest OS account name. Lowercase letters, digits, hyphens, underscores."""

    generate_password: bool | None = None
    """Generate a password for the account and store it in the secret manager."""

    ssh_public_key_secret_name: str | None | Unset = UNSET
    """Name of a plaintext secret holding the SSH public key to authorize on
    the account."""

    tags: list[str] | None = None
    """User-defined tags (DB-only)."""
