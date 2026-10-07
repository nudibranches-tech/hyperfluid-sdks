# this file is @generated
import typing as t

from ..serialization import StrEnum


class BackupPolicy(StrEnum):
    """The values of `BackupPolicy`; others are kept as received."""

    AUTOMATED = "automated"
    MANUAL = "manual"


BackupPolicyLiteral: t.TypeAlias = t.Literal["automated", "manual"]
"""The values of :class:`BackupPolicy`, which arguments take as plain strings too."""
