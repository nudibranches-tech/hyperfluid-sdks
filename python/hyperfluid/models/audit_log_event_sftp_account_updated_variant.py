# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_account_updated_log import SftpAccountUpdatedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventSftpAccountUpdatedVariant(BaseModel):
    """An SFTP account's access, bucket, prefix or source restriction changed."""

    data: SftpAccountUpdatedLog

    type: t.Literal["sftp_account_updated"] = "sftp_account_updated"
