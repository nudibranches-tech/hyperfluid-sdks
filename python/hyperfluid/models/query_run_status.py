# this file is @generated
import typing as t

from ..serialization import StrEnum


class QueryRunStatus(StrEnum):
    """Where a run started with `POST /api/v1/tiny-query/runs` stands."""

    RUNNING = "running"
    COMPLETED = "completed"
    FAILED = "failed"


QueryRunStatusLiteral: t.TypeAlias = t.Literal["running", "completed", "failed"]
"""The values of :class:`QueryRunStatus`, which arguments take as plain strings too."""
