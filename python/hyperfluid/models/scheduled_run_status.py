# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScheduledRunStatus(StrEnum):
    """Outcome of a saved query's most recent scheduled run.

    Mirrored into the DB column `last_status` (TEXT with a CHECK constraint on
    the same vocabulary) and into the OpenAPI spec as an `enum`, so every
    consumer — frontend via hey-api, operator via progenitor, SDK users — sees
    the same closed set instead of guessing at free-form text."""

    SUCCEEDED = "succeeded"
    FAILED = "failed"


ScheduledRunStatusLiteral: t.TypeAlias = t.Literal["succeeded", "failed"]
"""The values of :class:`ScheduledRunStatus`, which arguments take as plain strings too."""
