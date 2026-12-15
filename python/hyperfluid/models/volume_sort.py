# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeSort(StrEnum):
    """Sortable columns of an environment's volume list. A closed vocabulary: the
    repository maps each variant to a fixed `ORDER BY` fragment, so caller
    input never reaches the SQL."""

    NAME = "name"
    SIZE_GIB = "size_gib"
    PHASE = "phase"
    CREATED_AT = "created_at"


VolumeSortLiteral: t.TypeAlias = t.Literal["name", "size_gib", "phase", "created_at"]
"""The values of :class:`VolumeSort`, which arguments take as plain strings too."""
