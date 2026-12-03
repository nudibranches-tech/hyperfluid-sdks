# this file is @generated
import typing as t

from ..serialization import StrEnum


class ServiceLinkKind(StrEnum):
    """The kind of a service participating in a link. Constrained to the kinds the
    ServiceLink controller knows how to resolve into a pod selector + port.

    Object storage (shared Ceph/RGW) and the Hyperfluid platform control plane
    are deliberately NOT link kinds: both are effectively always-reachable
    (object storage is internet-exposed; the platform is a hard runtime
    dependency), so their egress lives unconditionally in every workload's
    baseline policy rather than being declared per-link (ADR-0021 §6–§7)."""

    AIRFLOW = "Airflow"
    """An Airflow environment's task and selected component pods — **consumer
    only**. The Airflow controller owns their egress policy; a ServiceLink
    contributes only the target's ingress allow."""
    CONTAINER_APP = "ContainerApp"
    """A CaaS workload — consumer or target (target port comes from the
    target ContainerApp's `spec.network.port`)."""
    HF_KEY_VALUE_CACHE = "HfKeyValueCache"
    """A managed Valkey/Redis cache (`:6379`)."""
    HF_RABBIT_MQ = "HfRabbitMq"
    """A managed RabbitMQ broker (`:5672`, AMQP), ADR-0055."""
    MANAGED_POSTGRE_SQL = "ManagedPostgreSQL"
    """A managed PostgreSQL database (`:5432`)."""
    TRINO = "Trino"
    """A Trino coordinator for a named DataDock instance (`:8443`, HTTPS)."""
    KAFKA = "Kafka"
    """A Strimzi-managed Kafka cluster for a named KafkaHfService instance
    (`:9092`, the in-cluster plaintext listener)."""
    PIPELINE = "Pipeline"
    """A harbor-scoped Pipeline — **consumer only**. A pipeline initiates
    connections (to Trino, ModelServing, object storage, …); nothing ever
    connects to a pipeline over the network, so it can never be a link
    target. The reconciler rejects a link naming `Pipeline` as its target
    with a clear condition (ADR-0021 Rollout §4)."""
    HF_VIRTUAL_MACHINE = "HfVirtualMachine"
    """A KubeVirt virtual machine (`HfVirtualMachine`) — consumer or target
    (ADR-0061). As a target it opens only the ports the VM declares in
    `spec.network.ports`, named by `targetPortNames` or `targetPorts`; the
    link never opens a port the VM does not currently declare."""
    DEV_WORKSTATION = "DevWorkstation"
    """A personal dev workstation — **consumer only** (ADR-0061, decision W).
    Nothing ever connects into a workstation over the network, so a link
    naming one as its target is refused by the CRD schema and by the
    reconciler."""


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
