# this file is @generated
import typing as t

from ..serialization import StrEnum


class AuditLogProtocol(StrEnum):
    """The protocol an object-storage gateway decision was served over: `sftp` for the SFTP
    front, `s3` for the S3 API (whose records carry no `protocol` at all)."""

    S3 = "s3"
    SFTP = "sftp"


AuditLogProtocolLiteral: t.TypeAlias = t.Literal["s3", "sftp"]
"""The values of :class:`AuditLogProtocol`, which arguments take as plain strings too."""
