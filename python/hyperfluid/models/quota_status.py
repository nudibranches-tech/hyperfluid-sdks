# this file is @generated
import typing as t

from ..serialization import StrEnum


class QuotaStatus(StrEnum):
    """The values of `QuotaStatus`; others are kept as received."""

    OK = "ok"
    WARNING = "warning"
    EXCEEDED = "exceeded"


QuotaStatusLiteral: t.TypeAlias = t.Literal["ok", "warning", "exceeded"]
"""The values of :class:`QuotaStatus`, which arguments take as plain strings too."""
