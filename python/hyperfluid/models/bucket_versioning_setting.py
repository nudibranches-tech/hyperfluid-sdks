# this file is @generated
import typing as t

from ..serialization import StrEnum


class BucketVersioningSetting(StrEnum):
    """What a bucket's versioning may be set to. It cannot go back to
    `unversioned`: an S3 bucket's versioning is suspended, never removed."""

    ENABLED = "enabled"
    SUSPENDED = "suspended"


BucketVersioningSettingLiteral: t.TypeAlias = t.Literal["enabled", "suspended"]
"""The values of :class:`BucketVersioningSetting`, which arguments take as plain strings too."""
