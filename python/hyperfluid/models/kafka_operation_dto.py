# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaOperationDto(StrEnum):
    """The values of `KafkaOperationDto`; others are kept as received."""

    READ = "read"
    WRITE = "write"
    CREATE = "create"
    DELETE = "delete"
    ALTER = "alter"
    DESCRIBE = "describe"
    DESCRIBE_CONFIGS = "describe_configs"
    ALTER_CONFIGS = "alter_configs"


KafkaOperationDtoLiteral: t.TypeAlias = t.Literal[
    "read",
    "write",
    "create",
    "delete",
    "alter",
    "describe",
    "describe_configs",
    "alter_configs",
]
"""The values of :class:`KafkaOperationDto`, which arguments take as plain strings too."""
