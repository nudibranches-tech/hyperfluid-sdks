# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_key_added_log import SftpKeyAddedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventSftpKeyAddedVariant(BaseModel):
    """An SSH key was authorized on an SFTP account (fingerprint only)."""

    data: SftpKeyAddedLog

    type: t.Literal["sftp_key_added"] = "sftp_key_added"
