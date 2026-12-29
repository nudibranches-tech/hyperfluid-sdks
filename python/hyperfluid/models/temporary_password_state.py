# this file is @generated
import typing as t

from ..serialization import StrEnum


class TemporaryPasswordState(StrEnum):
    """Where the caller's temporary password stands."""

    NONE = "none"
    PENDING = "pending"
    READY = "ready"
    EXPIRED = "expired"


TemporaryPasswordStateLiteral: t.TypeAlias = t.Literal[
    "none", "pending", "ready", "expired"
]
"""The values of :class:`TemporaryPasswordState`, which arguments take as plain strings too."""
