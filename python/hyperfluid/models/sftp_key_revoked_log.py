# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SftpKeyRevokedLog(BaseModel):
    """An authorized key of an SFTP account was revoked."""

    account_id: UUID

    actor: UUID

    fingerprint: str
    """`SHA256:<base64>` fingerprint of the key. Never the key itself."""

    harbor_id: UUID

    key_type: str

    login: str

    organization_id: UUID
