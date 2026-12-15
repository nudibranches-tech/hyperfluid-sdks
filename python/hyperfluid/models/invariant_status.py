# this file is @generated
import typing as t

from ..serialization import StrEnum


class InvariantStatus(StrEnum):
    """The values of `InvariantStatus`; others are kept as received."""

    PASS = "pass"
    FAIL = "fail"
    PENDING = "pending"
    SKIPPED = "skipped"


InvariantStatusLiteral: t.TypeAlias = t.Literal["pass", "fail", "pending", "skipped"]
"""The values of :class:`InvariantStatus`, which arguments take as plain strings too."""
