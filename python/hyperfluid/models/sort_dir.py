# this file is @generated
import typing as t

from ..serialization import StrEnum


class SortDir(StrEnum):
    """Direction of a list's `sort` column, sent as the `dir` query parameter.
    A list ignores it when no `sort` is given."""

    ASC = "asc"
    DESC = "desc"


SortDirLiteral: t.TypeAlias = t.Literal["asc", "desc"]
"""The values of :class:`SortDir`, which arguments take as plain strings too."""
