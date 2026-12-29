# this file is @generated
import typing as t

from ..serialization import StrEnum


class LogsInclude(StrEnum):
    """Which parts of a logs answer the caller wants computed."""

    ALL = "all"
    ENTRIES = "entries"
    FACETS = "facets"


LogsIncludeLiteral: t.TypeAlias = t.Literal["all", "entries", "facets"]
"""The values of :class:`LogsInclude`, which arguments take as plain strings too."""
