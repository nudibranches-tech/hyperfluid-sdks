# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeUnregisteredState(StrEnum):
    """Where a session without a console id stands."""

    PENDING = "pending"
    BLOCKED = "blocked"
    REFUSED = "refused"


CodeUnregisteredStateLiteral: t.TypeAlias = t.Literal["pending", "blocked", "refused"]
"""The values of :class:`CodeUnregisteredState`, which arguments take as plain strings too."""
