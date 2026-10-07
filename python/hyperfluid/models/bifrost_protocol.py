# this file is @generated
import typing as t

from ..serialization import StrEnum


class BifrostProtocol(StrEnum):
    """Bifrost protocol path (ADR-0022 event contract `protocol` field)."""

    PGWIRE = "pgwire"
    SQL = "sql"
    GRAPHQL = "graphql"
    OPENAPI = "openapi"
    VECTOR = "vector"
    FTS = "fts"


BifrostProtocolLiteral: t.TypeAlias = t.Literal[
    "pgwire", "sql", "graphql", "openapi", "vector", "fts"
]
"""The values of :class:`BifrostProtocol`, which arguments take as plain strings too."""
