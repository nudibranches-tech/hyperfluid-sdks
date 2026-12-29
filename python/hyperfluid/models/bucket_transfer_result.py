# this file is @generated
import typing as t

from ..serialization import StrEnum


class BucketTransferResult(StrEnum):
    """How far a copy or a move of objects is."""

    REQUESTED = "requested"
    COMPLETED = "completed"
    FAILED = "failed"


BucketTransferResultLiteral: t.TypeAlias = t.Literal["requested", "completed", "failed"]
"""The values of :class:`BucketTransferResult`, which arguments take as plain strings too."""
