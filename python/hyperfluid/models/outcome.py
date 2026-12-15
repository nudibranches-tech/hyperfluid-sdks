# this file is @generated
import typing as t

from ..serialization import StrEnum


class Outcome(StrEnum):
    """The values of `Outcome`; others are kept as received."""

    PASSED = "passed"
    FAILED = "failed"
    ERROR = "error"


OutcomeLiteral: t.TypeAlias = t.Literal["passed", "failed", "error"]
"""The values of :class:`Outcome`, which arguments take as plain strings too."""
