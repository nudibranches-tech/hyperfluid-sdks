# this file is @generated
import typing as t

from ..serialization import StrEnum


class NotScannedReason(StrEnum):
    """The values of `NotScannedReason`; others are kept as received."""

    IMAGE_NOT_PULLED = "image_not_pulled"
    NEVER_SCANNED = "never_scanned"
    SCAN_PENDING = "scan_pending"
    SCAN_FAILED = "scan_failed"


NotScannedReasonLiteral: t.TypeAlias = t.Literal[
    "image_not_pulled", "never_scanned", "scan_pending", "scan_failed"
]
"""The values of :class:`NotScannedReason`, which arguments take as plain strings too."""
