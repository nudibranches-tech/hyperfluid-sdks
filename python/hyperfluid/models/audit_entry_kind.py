# this file is @generated
import typing as t

from ..serialization import StrEnum


class AuditEntryKind(StrEnum):
    """A compacted SQL query (`query_traces`) or a single audited event (`access_events`)."""

    QUERY = "query"
    EVENT = "event"


AuditEntryKindLiteral: t.TypeAlias = t.Literal["query", "event"]
"""The values of :class:`AuditEntryKind`, which arguments take as plain strings too."""
