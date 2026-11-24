# this file is @generated
import typing as t

from ..serialization import StrEnum


class BucketVersioningRequestStatus(StrEnum):
    """What a versioning write asks for. `unset` is the escape door of a
    versioning the backend never held (a create-time setting the zone
    refused): it removes the setting, and is refused once the backend holds
    versioning or the bucket is under Object Lock."""

    ENABLED = "enabled"
    SUSPENDED = "suspended"
    UNSET = "unset"


BucketVersioningRequestStatusLiteral: t.TypeAlias = t.Literal[
    "enabled", "suspended", "unset"
]
"""The values of :class:`BucketVersioningRequestStatus`, which arguments take as plain strings too."""
