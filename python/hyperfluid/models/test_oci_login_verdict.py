# this file is @generated
import typing as t

from ..serialization import StrEnum


class TestOciLoginVerdict(StrEnum):
    """The values of `TestOciLoginVerdict`; others are kept as received."""

    AUTHENTICATED = "AUTHENTICATED"
    ANONYMOUS_ACCEPTED = "ANONYMOUS_ACCEPTED"


TestOciLoginVerdictLiteral: t.TypeAlias = t.Literal[
    "AUTHENTICATED", "ANONYMOUS_ACCEPTED"
]
"""The values of :class:`TestOciLoginVerdict`, which arguments take as plain strings too."""
