# this file is @generated
import typing as t

from ..serialization import StrEnum


class RefStatus(StrEnum):
    """The values of `RefStatus`; others are kept as received."""

    PENDING = "pending"
    DONE = "done"
    FAILED = "failed"
    SKIPPED = "skipped"


RefStatusLiteral: t.TypeAlias = t.Literal["pending", "done", "failed", "skipped"]
"""The values of :class:`RefStatus`, which arguments take as plain strings too."""
