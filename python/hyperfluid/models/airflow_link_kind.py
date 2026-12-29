# this file is @generated
import typing as t

from ..serialization import StrEnum


class AirflowLinkKind(StrEnum):
    """The service kinds an environment may be granted egress to."""

    MANAGED_POSTGRE_SQL = "ManagedPostgreSQL"
    CONTAINER_APP = "ContainerApp"
    KAFKA = "Kafka"
    HF_KEY_VALUE_CACHE = "HfKeyValueCache"
    TRINO = "Trino"


AirflowLinkKindLiteral: t.TypeAlias = t.Literal[
    "ManagedPostgreSQL", "ContainerApp", "Kafka", "HfKeyValueCache", "Trino"
]
"""The values of :class:`AirflowLinkKind`, which arguments take as plain strings too."""
