# this file is @generated
import typing as t

from ..serialization import StrEnum


class InventoryKind(StrEnum):
    """The values of `InventoryKind`; others are kept as received."""

    CONTAINER_APP = "container_app"
    MANAGED_POSTGRESQL = "managed_postgresql"
    KAFKA = "kafka"
    KV_CACHE = "kv_cache"
    RABBITMQ = "rabbitmq"
    VIRTUAL_MACHINE = "virtual_machine"
    VOLUME = "volume"
    AIRFLOW = "airflow"
    NEXTFLOW = "nextflow"
    APP_INSTANCE = "app_instance"
    COMPUTE_DOCK = "compute_dock"
    BACKUP_TARGET = "backup_target"
    SQL_ENGINE = "sql_engine"
    CATALOG = "catalog"
    REGISTRY_PROJECT = "registry_project"
    PIPELINE = "pipeline"
    SCHEDULED_QUERY = "scheduled_query"
    DASHBOARD = "dashboard"
    AI_AGENT = "ai_agent"
    DEV_WORKSTATION = "dev_workstation"
    CODE_SESSION = "code_session"
    MODEL_SERVING = "model_serving"
    HF_BUCKET = "hf_bucket"
    VOLUME_BACKUP_SCHEDULE = "volume_backup_schedule"
    GITHUB_RUNNER = "github_runner"
    FORGEJO_RUNNER = "forgejo_runner"
    USER_POOL = "user_pool"
    FLINK_DEPLOYMENT = "flink_deployment"
    STREAM_CONNECTOR = "stream_connector"


InventoryKindLiteral: t.TypeAlias = t.Literal[
    "container_app",
    "managed_postgresql",
    "kafka",
    "kv_cache",
    "rabbitmq",
    "virtual_machine",
    "volume",
    "airflow",
    "nextflow",
    "app_instance",
    "compute_dock",
    "backup_target",
    "sql_engine",
    "catalog",
    "registry_project",
    "pipeline",
    "scheduled_query",
    "dashboard",
    "ai_agent",
    "dev_workstation",
    "code_session",
    "model_serving",
    "hf_bucket",
    "volume_backup_schedule",
    "github_runner",
    "forgejo_runner",
    "user_pool",
    "flink_deployment",
    "stream_connector",
]
"""The values of :class:`InventoryKind`, which arguments take as plain strings too."""
