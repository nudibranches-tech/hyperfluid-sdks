# this file is @generated
import typing as t

from ..serialization import StrEnum


class RequestClosure(StrEnum):
    """The values of `RequestClosure`; others are kept as received."""

    REJECTED = "rejected"
    CANCELLED = "cancelled"
    EXPIRED = "expired"


RequestClosureLiteral: t.TypeAlias = t.Literal["rejected", "cancelled", "expired"]
"""The values of :class:`RequestClosure`, which arguments take as plain strings too."""
