# this file is @generated
import typing as t

from ..serialization import StrEnum


class EncryptionAtRest(StrEnum):
    """What Hyperfluid does about encryption at rest on a zone's new buckets. It
    says what the platform adds, never what the disks do."""

    PLATFORM_SSE_S3 = "platform_sse_s3"
    NOT_ADDED_BY_PLATFORM = "not_added_by_platform"
    PROVIDER_MANAGED = "provider_managed"


EncryptionAtRestLiteral: t.TypeAlias = t.Literal[
    "platform_sse_s3", "not_added_by_platform", "provider_managed"
]
"""The values of :class:`EncryptionAtRest`, which arguments take as plain strings too."""
