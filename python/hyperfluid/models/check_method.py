# this file is @generated
import typing as t

from ..serialization import StrEnum


class CheckMethod(StrEnum):
    """The values of `CheckMethod`; others are kept as received."""

    SOURCE = "source"
    LOCAL = "local"


CheckMethodLiteral: t.TypeAlias = t.Literal["source", "local"]
"""The values of :class:`CheckMethod`, which arguments take as plain strings too."""
