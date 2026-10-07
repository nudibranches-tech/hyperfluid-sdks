# this file is @generated
import typing as t

from ..serialization import StrEnum


class PipelineStatusFilter(StrEnum):
    """Server-side status filter for `GET .../pipelines`, over the `suspended`
    column (persisted from the CRD — see the `pipelines.suspended` migration)."""

    ACTIVE = "active"
    SUSPENDED = "suspended"
    ALL = "all"


PipelineStatusFilterLiteral: t.TypeAlias = t.Literal["active", "suspended", "all"]
"""The values of :class:`PipelineStatusFilter`, which arguments take as plain strings too."""
