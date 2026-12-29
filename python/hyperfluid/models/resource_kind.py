# this file is @generated
import typing as t

from ..serialization import StrEnum


class ResourceKind(StrEnum):
    """Which monitoring target family a rule watches. One variant per
    `MonitoringTarget`, because that is what decides how `resource_ref` is
    resolved into a live target at evaluation time."""

    POSTGRES = "postgres"
    MODEL = "model"
    CONTAINER_APP = "container_app"
    TRINO = "trino"
    KAFKA = "kafka"
    HF_KEY_VALUE_CACHE = "hf_key_value_cache"
    HF_RABBITMQ = "hf_rabbitmq"
    DEV_WORKSTATION = "dev_workstation"
    GITHUB_RUNNER_POOL = "github_runner_pool"
    SCHEDULED_QUERY = "scheduled_query"
    STREAM_CONNECTOR = "stream_connector"
    FLINK_DEPLOYMENT = "flink_deployment"
    KAFKA_REPLICATION = "kafka_replication"


ResourceKindLiteral: t.TypeAlias = t.Literal[
    "postgres",
    "model",
    "container_app",
    "trino",
    "kafka",
    "hf_key_value_cache",
    "hf_rabbitmq",
    "dev_workstation",
    "github_runner_pool",
    "scheduled_query",
    "stream_connector",
    "flink_deployment",
    "kafka_replication",
]
"""The values of :class:`ResourceKind`, which arguments take as plain strings too."""
