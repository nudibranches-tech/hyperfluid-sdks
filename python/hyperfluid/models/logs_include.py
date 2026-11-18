# this file is @generated
import typing as t

from ..serialization import StrEnum


class LogsInclude(StrEnum):
    """Which parts of a logs answer the caller wants computed (ADR-0064 §4.1).

    `all` (default) is the historical behaviour: entries, sources and
    histogram in one answer. `entries` sends one query, `facets` sends the two
    facet queries and never the entries query."""

    ALL = "all"
    ENTRIES = "entries"
    FACETS = "facets"


LogsIncludeLiteral: t.TypeAlias = t.Literal["all", "entries", "facets"]
"""The values of :class:`LogsInclude`, which arguments take as plain strings too."""
