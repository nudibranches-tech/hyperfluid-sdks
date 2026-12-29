# this file is @generated
import typing as t

from ..serialization import StrEnum


class ServiceLinkKind(StrEnum):
    """The kind of a service participating in a link."""

    AIRFLOW = "Airflow"
    """An Airflow environment's task and selected component pods — **consumer
    only**."""
    CONTAINER_APP = "ContainerApp"
    """A CaaS workload — consumer or target (target port comes from the
    target ContainerApp's `spec.network.port`)."""
    HF_KEY_VALUE_CACHE = "HfKeyValueCache"
    """A managed Valkey/Redis cache (`:6379`)."""
    HF_RABBIT_MQ = "HfRabbitMq"
    """A managed RabbitMQ broker (`:5672`, AMQP)."""
    MANAGED_POSTGRE_SQL = "ManagedPostgreSQL"
    """A managed PostgreSQL database (`:5432`)."""
    TRINO = "Trino"
    """A Trino coordinator for a named DataDock instance (`:8443`, HTTPS)."""
    KAFKA = "Kafka"
    """A managed Kafka cluster, by the name of its KafkaHFService (`:9092`, the in-cluster
    plaintext listener)."""
    PIPELINE = "Pipeline"
    """A harbor-scoped Pipeline — **consumer only**. A pipeline initiates connections (to Trino,
    ModelServing, object storage, …); nothing ever connects to a pipeline over the network, so
    it can never be a link target. A link naming `Pipeline` as its target is refused."""
    HF_VIRTUAL_MACHINE = "HfVirtualMachine"
    """A virtual machine (`HfVirtualMachine`), consumer or target. As a target it opens only the
    ports the VM declares in `spec.network.ports`, named by `targetPortNames` or `targetPorts`;
    the link never opens a port the VM does not currently declare."""
    DEV_WORKSTATION = "DevWorkstation"
    """A personal dev workstation — **consumer only**. Nothing ever connects
    into a workstation over the network, so a link naming one as its target is refused."""


ServiceLinkKindLiteral: t.TypeAlias = t.Literal[
    "Airflow",
    "ContainerApp",
    "HfKeyValueCache",
    "HfRabbitMq",
    "ManagedPostgreSQL",
    "Trino",
    "Kafka",
    "Pipeline",
    "HfVirtualMachine",
    "DevWorkstation",
]
"""The values of :class:`ServiceLinkKind`, which arguments take as plain strings too."""
