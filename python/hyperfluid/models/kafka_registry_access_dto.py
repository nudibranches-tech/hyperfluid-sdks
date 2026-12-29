# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaRegistryAccessDto(StrEnum):
    """Schema registry role of an application client. Absent: none."""

    READ = "read"
    WRITE = "write"


KafkaRegistryAccessDtoLiteral: t.TypeAlias = t.Literal["read", "write"]
"""The values of :class:`KafkaRegistryAccessDto`, which arguments take as plain strings too."""
