# this file is @generated
import typing as t

from ..serialization import StrEnum


class TransferConflict(StrEnum):
    """What to do with an object that already exists at the destination."""

    FAIL = "fail"
    SKIP = "skip"
    OVERWRITE = "overwrite"


TransferConflictLiteral: t.TypeAlias = t.Literal["fail", "skip", "overwrite"]
"""The values of :class:`TransferConflict`, which arguments take as plain strings too."""
