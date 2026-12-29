# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaExternalListenerDto(StrEnum):
    """Which external listener the platform currently renders for the cluster."""

    NONE = "none"
    LEGACY_NODE_PORT = "legacy_node_port"
    GATEWAY = "gateway"


KafkaExternalListenerDtoLiteral: t.TypeAlias = t.Literal[
    "none", "legacy_node_port", "gateway"
]
"""The values of :class:`KafkaExternalListenerDto`, which arguments take as plain strings too."""
