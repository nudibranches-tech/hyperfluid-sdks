# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaOffsetTargetKind(StrEnum):
    """Where a reset moves the offsets to."""

    EARLIEST = "earliest"
    LATEST = "latest"
    TIMESTAMP = "timestamp"
    OFFSET = "offset"


KafkaOffsetTargetKindLiteral: t.TypeAlias = t.Literal[
    "earliest", "latest", "timestamp", "offset"
]
"""The values of :class:`KafkaOffsetTargetKind`, which arguments take as plain strings too."""
