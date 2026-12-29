# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaHfPhase(StrEnum):
    """The lifecycle of a client or an access row, as the platform reports it. `deleting` is also set
    as soon as a user deletes it."""

    PENDING = "pending"
    READY = "ready"
    FAILED = "failed"
    DELETING = "deleting"


KafkaHfPhaseLiteral: t.TypeAlias = t.Literal["pending", "ready", "failed", "deleting"]
"""The values of :class:`KafkaHfPhase`, which arguments take as plain strings too."""
