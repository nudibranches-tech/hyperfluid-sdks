# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_key_revoked_log import SftpKeyRevokedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventSftpKeyRevokedVariant(BaseModel):
    """An authorized SSH key of an SFTP account was revoked (fingerprint only)."""

    data: SftpKeyRevokedLog

    type: t.Literal["sftp_key_revoked"] = "sftp_key_revoked"
