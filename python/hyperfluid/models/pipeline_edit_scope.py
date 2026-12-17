# this file is @generated
import typing as t

from ..serialization import StrEnum


class PipelineEditScope(StrEnum):
    """What an edit can change on a pipeline."""

    FULL = "full"
    SCHEDULE_ONLY = "schedule_only"


PipelineEditScopeLiteral: t.TypeAlias = t.Literal["full", "schedule_only"]
"""The values of :class:`PipelineEditScope`, which arguments take as plain strings too."""
