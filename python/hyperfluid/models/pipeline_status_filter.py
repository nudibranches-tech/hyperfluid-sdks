# this file is @generated
import typing as t

from ..serialization import StrEnum


class PipelineStatusFilter(StrEnum):
    """Status filter for `GET .../pipelines`."""

    ACTIVE = "active"
    SUSPENDED = "suspended"
    ALL = "all"


PipelineStatusFilterLiteral: t.TypeAlias = t.Literal["active", "suspended", "all"]
"""The values of :class:`PipelineStatusFilter`, which arguments take as plain strings too."""
