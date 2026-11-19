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
    CONTAINER_APP = "ContainerApp"
    HF_KEY_VALUE_CACHE = "HfKeyValueCache"
    HF_RABBIT_MQ = "HfRabbitMq"
    MANAGED_POSTGRE_SQL = "ManagedPostgreSQL"
    TRINO = "Trino"
    KAFKA = "Kafka"
    PIPELINE = "Pipeline"
    HF_VIRTUAL_MACHINE = "HfVirtualMachine"
    DEV_WORKSTATION = "DevWorkstation"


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
