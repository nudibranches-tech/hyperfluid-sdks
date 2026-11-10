# this file is @generated
import typing as t

from ..serialization import StrEnum


class RabbitMqPlugin(StrEnum):
    """Optional RabbitMQ plugins a user can opt into. The management, Prometheus
    and Kubernetes peer-discovery plugins are always on and are not listed here.
    This is an allowlist: anything else could break the cluster or escape the
    tenant."""

    STREAM = "stream"
    SHOVEL = "shovel"
    FEDERATION = "federation"
    MQTT = "mqtt"


RabbitMqPluginLiteral: t.TypeAlias = t.Literal["stream", "shovel", "federation", "mqtt"]
"""The values of :class:`RabbitMqPlugin`, which arguments take as plain strings too."""
