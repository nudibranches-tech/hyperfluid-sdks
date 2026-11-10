# this file is @generated
import typing as t

from ..serialization import StrEnum


class WorkloadKind(StrEnum):
    """What kind of workload a container belongs to, as the operator's inventory
    classifies it (label-first, then ownerRef-chain — see
    `hf_bin_operator::domain::workload_inventory::owner`, P2a). Serialized
    verbatim (no `rename_all`) so the wire string is the bare Rust variant
    name, matching `ServiceLinkKind`'s own convention — the overlapping
    variants (`ContainerApp`, `Pipeline`, `Airflow`, `Trino`, `Kafka`,
    `ManagedPostgreSQL`, `HfKeyValueCache`) must read identically in the
    environment-map and the workload-security views for the same resource."""

    CONTAINER_APP = "ContainerApp"
    APP_INSTANCE = "AppInstance"
    PIPELINE = "Pipeline"
    AIRFLOW = "Airflow"
    COMPUTE_DOCK = "ComputeDock"
    DEV_WORKSTATION = "DevWorkstation"
    AI_AGENT = "AiAgent"
    AGENT = "Agent"
    GITHUB_RUNNER = "GithubRunner"
    FORGEJO_RUNNER = "ForgejoRunner"
    MODEL_SERVING = "ModelServing"
    MANAGED_POSTGRE_SQL = "ManagedPostgreSQL"
    HF_KEY_VALUE_CACHE = "HfKeyValueCache"
    HF_RABBIT_MQ = "HfRabbitMq"
    KAFKA = "Kafka"
    TRINO = "Trino"
    REGISTRY = "Registry"
    PLATFORM = "Platform"
    OTHER = "Other"


WorkloadKindLiteral: t.TypeAlias = t.Literal[
    "ContainerApp",
    "AppInstance",
    "Pipeline",
    "Airflow",
    "ComputeDock",
    "DevWorkstation",
    "AiAgent",
    "Agent",
    "GithubRunner",
    "ForgejoRunner",
    "ModelServing",
    "ManagedPostgreSQL",
    "HfKeyValueCache",
    "HfRabbitMq",
    "Kafka",
    "Trino",
    "Registry",
    "Platform",
    "Other",
]
"""The values of :class:`WorkloadKind`, which arguments take as plain strings too."""
