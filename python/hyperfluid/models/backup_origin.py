# this file is @generated
import typing as t

from ..serialization import StrEnum


class BackupOrigin(StrEnum):
    """Whether the backup was user-initiated or produced by a scheduled run that
    the platform adopted."""

    MANUAL = "manual"
    SCHEDULED = "scheduled"


BackupOriginLiteral: t.TypeAlias = t.Literal["manual", "scheduled"]
"""The values of :class:`BackupOrigin`, which arguments take as plain strings too."""
