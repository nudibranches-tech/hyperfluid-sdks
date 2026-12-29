# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaTopicDrift(StrEnum):
    """The values of `KafkaTopicDrift`; others are kept as received."""

    IN_SYNC = "in_sync"
    UNMANAGED = "unmanaged"
    MISSING_ON_BROKER = "missing_on_broker"
    UNKNOWN = "unknown"


KafkaTopicDriftLiteral: t.TypeAlias = t.Literal[
    "in_sync", "unmanaged", "missing_on_broker", "unknown"
]
"""The values of :class:`KafkaTopicDrift`, which arguments take as plain strings too."""
