# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SftpKeyAddedLog(BaseModel):
    """An SSH public key was authorized on an SFTP account."""

    account_id: UUID

    actor: UUID

    fingerprint: str
    """`SHA256:<base64>` fingerprint of the key. Never the key itself."""

    harbor_id: UUID

    key_type: str

    login: str

    organization_id: UUID
