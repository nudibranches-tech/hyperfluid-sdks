# this file is @generated
import typing as t

from ..serialization import StrEnum


class BuildTestState(StrEnum):
    """The values of `BuildTestState`; others are kept as received."""

    PASSED = "passed"
    FAILED = "failed"
    SKIPPED = "skipped"


BuildTestStateLiteral: t.TypeAlias = t.Literal["passed", "failed", "skipped"]
"""The values of :class:`BuildTestState`, which arguments take as plain strings too."""
