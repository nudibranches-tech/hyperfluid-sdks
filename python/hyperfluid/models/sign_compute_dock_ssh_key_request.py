# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SignComputeDockSshKeyRequest(BaseModel):
    """The `SignComputeDockSshKeyRequest` object."""

    public_key: str
    """The caller's SSH **public** key in OpenSSH authorized-keys format
    (e.g. `ssh-ed25519 AAAA... user@host`). Never a private key."""
