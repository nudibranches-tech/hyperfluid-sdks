# this file is @generated
import typing as t

from ..serialization import StrEnum


class PipelineSort(StrEnum):
    """Sortable columns of the pipeline list (`sort` on `GET .../pipelines`). A
    closed vocabulary: the repository maps each variant to a fixed `ORDER BY`
    fragment, so caller input never reaches the SQL."""

    NAME = "name"
    SUSPENDED = "suspended"
    CREATED_AT = "created_at"


PipelineSortLiteral: t.TypeAlias = t.Literal["name", "suspended", "created_at"]
"""The values of :class:`PipelineSort`, which arguments take as plain strings too."""
