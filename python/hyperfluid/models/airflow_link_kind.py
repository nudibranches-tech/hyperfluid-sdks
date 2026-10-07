# this file is @generated
import typing as t

from ..serialization import StrEnum


class AirflowLinkKind(StrEnum):
    """The service kinds an environment may be granted egress to — exactly the
    kinds the ServiceLink controller's `pod_selector_labels` can resolve into a
    pod selector + port (`Pipeline` is deliberately absent: nothing connects
    *to* a pipeline). Serialised PascalCase like `ServiceLinkKind` so the
    operator maps 1:1.

    `Trino` is the door a managed Trino connection needs. It is not the
    governed-SQL path from DAG code — that one goes through Bifrost and is part
    of the task-egress baseline, which is why this kind used to be absent —
    but a connection that hands `TrinoHook` a coordinator address needs the
    coordinator reachable, and a connection implies its own link so the path
    opens with the connection and closes when it is withdrawn."""

    MANAGED_POSTGRE_SQL = "ManagedPostgreSQL"
    CONTAINER_APP = "ContainerApp"
    KAFKA = "Kafka"
    HF_KEY_VALUE_CACHE = "HfKeyValueCache"
    TRINO = "Trino"


AirflowLinkKindLiteral: t.TypeAlias = t.Literal[
    "ManagedPostgreSQL", "ContainerApp", "Kafka", "HfKeyValueCache", "Trino"
]
"""The values of :class:`AirflowLinkKind`, which arguments take as plain strings too."""
