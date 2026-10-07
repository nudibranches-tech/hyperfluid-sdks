# this file is @generated
import typing as t

from ..serialization import StrEnum


class SortDir(StrEnum):
    """The values of `SortDir`; others are kept as received."""

    ASC = "asc"
    DESC = "desc"


SortDirLiteral: t.TypeAlias = t.Literal["asc", "desc"]
"""The values of :class:`SortDir`, which arguments take as plain strings too."""
