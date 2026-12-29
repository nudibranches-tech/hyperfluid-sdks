# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaHfReplicationPhase(StrEnum):
    """The phase of a replication, as the platform reports it. The row is `deleting` from the user
    DELETE until the platform's cleanup removes it."""

    PENDING = "pending"
    RUNNING = "running"
    FAILED = "failed"
    DELETING = "deleting"


KafkaHfReplicationPhaseLiteral: t.TypeAlias = t.Literal[
    "pending", "running", "failed", "deleting"
]
"""The values of :class:`KafkaHfReplicationPhase`, which arguments take as plain strings too."""
