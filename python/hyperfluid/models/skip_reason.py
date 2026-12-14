# this file is @generated
import typing as t

from ..serialization import StrEnum


class SkipReason(StrEnum):
    """Why an invariant was skipped: never a pass in disguise."""

    NOTHING_TO_CHECK = "nothing_to_check"
    NOT_CHECKABLE_YET = "not_checkable_yet"


SkipReasonLiteral: t.TypeAlias = t.Literal["nothing_to_check", "not_checkable_yet"]
"""The values of :class:`SkipReason`, which arguments take as plain strings too."""
