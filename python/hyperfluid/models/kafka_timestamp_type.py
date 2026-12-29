# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaTimestampType(StrEnum):
    """The values of `KafkaTimestampType`; others are kept as received."""

    CREATE_TIME = "create_time"
    LOG_APPEND_TIME = "log_append_time"


KafkaTimestampTypeLiteral: t.TypeAlias = t.Literal["create_time", "log_append_time"]
"""The values of :class:`KafkaTimestampType`, which arguments take as plain strings too."""
