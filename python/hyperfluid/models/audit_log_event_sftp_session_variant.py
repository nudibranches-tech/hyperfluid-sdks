# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_session_event_log import SftpSessionEventLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventSftpSessionVariant(BaseModel):
    """A connection-level event of the SFTP front (login, failed login, ban,
    pre-auth refusal, disconnect), attributed to the organization whose
    endpoint received the connection."""

    data: SftpSessionEventLog

    type: t.Literal["sftp_session"] = "sftp_session"
