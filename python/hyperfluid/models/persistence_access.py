# this file is @generated
import typing as t

from ..serialization import StrEnum


class PersistenceAccess(StrEnum):
    """How the replicas of a `ContainerApp` reach one persistent volume."""

    EXCLUSIVE = "exclusive"
    SHARED = "shared"
    PER_REPLICA = "perReplica"


PersistenceAccessLiteral: t.TypeAlias = t.Literal["exclusive", "shared", "perReplica"]
"""The values of :class:`PersistenceAccess`, which arguments take as plain strings too."""
