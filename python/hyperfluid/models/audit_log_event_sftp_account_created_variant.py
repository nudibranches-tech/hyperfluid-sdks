# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_account_created_log import SftpAccountCreatedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventSftpAccountCreatedVariant(BaseModel):
    """An SFTP account was created (ADR-0067 D7). Best-effort emitter,
    recorded before the account is provisioned."""

    data: SftpAccountCreatedLog

    type: t.Literal["sftp_account_created"] = "sftp_account_created"
