# this file is @generated
import typing as t

from ..serialization import StrEnum


class BucketOptionUnavailable(StrEnum):
    """Why an option cannot be set on a bucket of a zone: one enum for every
    option, shared by the zone listing, the create refusals and the bucket
    doors (the versioning door's answer included)."""

    BACKEND_UNSUPPORTED = "backend_unsupported"
    GATEWAY_RELEASE = "gateway_release"
    CAPABILITIES_UNKNOWN = "capabilities_unknown"
    REQUIRES_VERSIONING = "requires_versioning"
    NOT_PROVEN_ON_DRIVER = "not_proven_on_driver"
    AUDIT_DISABLED = "audit_disabled"


BucketOptionUnavailableLiteral: t.TypeAlias = t.Literal[
    "backend_unsupported",
    "gateway_release",
    "capabilities_unknown",
    "requires_versioning",
    "not_proven_on_driver",
    "audit_disabled",
]
"""The values of :class:`BucketOptionUnavailable`, which arguments take as plain strings too."""
