# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaReadFrom(StrEnum):
    """Where a read starts."""

    EARLIEST = "earliest"
    LATEST = "latest"
    OFFSET = "offset"
    TIMESTAMP = "timestamp"


KafkaReadFromLiteral: t.TypeAlias = t.Literal[
    "earliest", "latest", "offset", "timestamp"
]
"""The values of :class:`KafkaReadFrom`, which arguments take as plain strings too."""
