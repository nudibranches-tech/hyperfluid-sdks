# this file is @generated
import typing as t

from ..serialization import StrEnum


class SftpAccess(StrEnum):
    """What an account's login may do in its home. Stored as text, and mapped to
    bucket grants by the extension (`hf_console_sftp::domain::access_grants`)."""

    UPLOAD_ONLY = "upload_only"
    READ_ONLY = "read_only"
    READ_WRITE = "read_write"


SftpAccessLiteral: t.TypeAlias = t.Literal["upload_only", "read_only", "read_write"]
"""The values of :class:`SftpAccess`, which arguments take as plain strings too."""
