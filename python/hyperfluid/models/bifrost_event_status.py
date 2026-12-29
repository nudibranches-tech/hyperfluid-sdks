# this file is @generated
import typing as t

from ..serialization import StrEnum


class BifrostEventStatus(StrEnum):
    """Bifrost event outcome."""

    OK = "ok"
    ERROR = "error"


BifrostEventStatusLiteral: t.TypeAlias = t.Literal["ok", "error"]
"""The values of :class:`BifrostEventStatus`, which arguments take as plain strings too."""
