# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArgocdSyncStatus(StrEnum):
    """The values of `ArgocdSyncStatus`; others are kept as received."""

    SYNCED = "synced"
    OUT_OF_SYNC = "out_of_sync"
    UNKNOWN = "unknown"


ArgocdSyncStatusLiteral: t.TypeAlias = t.Literal["synced", "out_of_sync", "unknown"]
"""The values of :class:`ArgocdSyncStatus`, which arguments take as plain strings too."""
