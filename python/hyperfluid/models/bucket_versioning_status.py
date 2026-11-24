# this file is @generated
import typing as t

from ..serialization import StrEnum


class BucketVersioningStatus(StrEnum):
    """What the backend holds for the bucket."""

    UNVERSIONED = "unversioned"
    ENABLED = "enabled"
    SUSPENDED = "suspended"
    UNKNOWN = "unknown"


BucketVersioningStatusLiteral: t.TypeAlias = t.Literal[
    "unversioned", "enabled", "suspended", "unknown"
]
"""The values of :class:`BucketVersioningStatus`, which arguments take as plain strings too."""
