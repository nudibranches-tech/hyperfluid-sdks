# this file is @generated
import typing as t

from ..serialization import StrEnum


class EgressOpeningSourceDto(StrEnum):
    """The values of `EgressOpeningSourceDto`; others are kept as received."""

    STORAGE_BACKEND = "storage_backend"
    ESCALATION = "escalation"
    OTHER = "other"


EgressOpeningSourceDtoLiteral: t.TypeAlias = t.Literal[
    "storage_backend", "escalation", "other"
]
"""The values of :class:`EgressOpeningSourceDto`, which arguments take as plain strings too."""
