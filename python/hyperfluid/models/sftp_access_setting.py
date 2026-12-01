# this file is @generated
import typing as t

from ..serialization import StrEnum


class SftpAccessSetting(StrEnum):
    """What an SFTP account's login may do, spelled like the console's SFTP
    accounts API (`upload_only`, `read_only`, `read_write`)."""

    UPLOAD_ONLY = "upload_only"
    READ_ONLY = "read_only"
    READ_WRITE = "read_write"


SftpAccessSettingLiteral: t.TypeAlias = t.Literal[
    "upload_only", "read_only", "read_write"
]
"""The values of :class:`SftpAccessSetting`, which arguments take as plain strings too."""
