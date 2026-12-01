# this file is @generated
import typing as t

from ..serialization import StrEnum


class SftpSessionEventKind(StrEnum):
    """The connection-level event kinds of the SFTP front (s0 ADR-014 D13)."""

    PREAUTH_REJECTED = "preauth_rejected"
    AUTH_FAILED = "auth_failed"
    BANNED = "banned"
    AUTH_SUCCEEDED = "auth_succeeded"
    DISCONNECTED = "disconnected"


SftpSessionEventKindLiteral: t.TypeAlias = t.Literal[
    "preauth_rejected", "auth_failed", "banned", "auth_succeeded", "disconnected"
]
"""The values of :class:`SftpSessionEventKind`, which arguments take as plain strings too."""
