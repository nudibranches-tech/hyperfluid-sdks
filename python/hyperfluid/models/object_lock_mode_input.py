# this file is @generated
import typing as t

from ..serialization import StrEnum


class ObjectLockModeInput(StrEnum):
    """The two retention modes."""

    GOVERNANCE = "governance"
    COMPLIANCE = "compliance"


ObjectLockModeInputLiteral: t.TypeAlias = t.Literal["governance", "compliance"]
"""The values of :class:`ObjectLockModeInput`, which arguments take as plain strings too."""
