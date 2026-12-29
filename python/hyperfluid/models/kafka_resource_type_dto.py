# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaResourceTypeDto(StrEnum):
    """The values of `KafkaResourceTypeDto`; others are kept as received."""

    TOPIC = "topic"
    GROUP = "group"
    TRANSACTIONAL_ID = "transactional_id"


KafkaResourceTypeDtoLiteral: t.TypeAlias = t.Literal[
    "topic", "group", "transactional_id"
]
"""The values of :class:`KafkaResourceTypeDto`, which arguments take as plain strings too."""
