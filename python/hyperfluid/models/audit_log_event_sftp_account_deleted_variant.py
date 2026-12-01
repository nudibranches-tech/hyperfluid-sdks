# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_account_deleted_log import SftpAccountDeletedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventSftpAccountDeletedVariant(BaseModel):
    """An SFTP account was deleted."""

    data: SftpAccountDeletedLog

    type: t.Literal["sftp_account_deleted"] = "sftp_account_deleted"
