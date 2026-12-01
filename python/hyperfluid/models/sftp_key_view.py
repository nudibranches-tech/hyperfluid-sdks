# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SftpKeyView(BaseModel):
    """One authorized public key."""

    created_at: datetime

    fingerprint: str
    """`SHA256:…`, what `ssh-keygen -lf` prints and what s0 matches."""

    id: UUID

    key_type: str
    """`ssh-ed25519` or `ecdsa-sha2-nistp256`."""

    public_key: str
    """The OpenSSH public key text."""

    label: str | None = None
