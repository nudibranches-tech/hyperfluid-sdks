# this file is @generated
import typing as t

from ..serialization import StrEnum


class BucketObjectLockStatus(StrEnum):
    """Whether the bucket is under Object Lock."""

    ENABLED = "enabled"
    NOT_ENABLED = "not_enabled"
    UNKNOWN = "unknown"


BucketObjectLockStatusLiteral: t.TypeAlias = t.Literal[
    "enabled", "not_enabled", "unknown"
]
"""The values of :class:`BucketObjectLockStatus`, which arguments take as plain strings too."""
