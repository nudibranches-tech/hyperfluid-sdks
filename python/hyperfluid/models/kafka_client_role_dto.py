# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaClientRoleDto(StrEnum):
    """The role of a Kafka client (snake_case on the wire)."""

    APPLICATION = "application"
    CONSOLE = "console"
    OPS = "ops"
    REGISTRY = "registry"
    CONNECT = "connect"
    MIRROR = "mirror"


KafkaClientRoleDtoLiteral: t.TypeAlias = t.Literal[
    "application", "console", "ops", "registry", "connect", "mirror"
]
"""The values of :class:`KafkaClientRoleDto`, which arguments take as plain strings too."""
