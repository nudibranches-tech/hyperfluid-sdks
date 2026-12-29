# this file is @generated
import typing as t

from ..serialization import StrEnum


class WorkloadKind(StrEnum):
    """What kind of workload a container belongs to. A product has the same name here as in the
    environment map."""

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
