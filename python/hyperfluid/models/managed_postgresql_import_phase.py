# this file is @generated
import typing as t

from ..serialization import StrEnum


class ManagedPostgresqlImportPhase(StrEnum):
    """Lifecycle phase of an import. `Downloading` / `Restoring` are read off the
    Job pod's init (`fetch`) vs main (`restore`) container state."""

    PENDING = "Pending"
    DOWNLOADING = "Downloading"
    RESTORING = "Restoring"
    COMPLETED = "Completed"
    FAILED = "Failed"
    DELETING = "Deleting"


ManagedPostgresqlImportPhaseLiteral: t.TypeAlias = t.Literal[
    "Pending", "Downloading", "Restoring", "Completed", "Failed", "Deleting"
]
"""The values of :class:`ManagedPostgresqlImportPhase`, which arguments take as plain strings too."""
