# this file is @generated
import typing as t

from ..serialization import StrEnum


class OrgFeature(StrEnum):
    """The per-org sellable feature entitlements.

    Every variant maps 1:1 onto a [`ConsoleConfigFeatureFlag`] variant — the
    deployment-wide Helm flag stays the kill switch and the org entitlement
    decides within it (`effective = global AND org`). Deployment-posture flags
    (`ShowMarketing`, `ShowDemoBanner`) deliberately have no
    counterpart here: they are unauthenticated-bootstrap state, not
    entitlements."""

    AIRFLOW_ENABLED = "airflow_enabled"
    SAPIENCE_AGENT_ENABLED = "sapience_agent_enabled"
    SAPIENCE_RESOURCES_ENABLED = "sapience_resources_enabled"
    ONTOLOGY_ENABLED = "ontology_enabled"
    ALERTING_ENABLED = "alerting_enabled"
    MODEL_SERVING_ENABLED = "model_serving_enabled"
    CI_FARM_ENABLED = "ci_farm_enabled"
    KAFKA_ENABLED = "kafka_enabled"
    SCHEDULED_QUERIES_ENABLED = "scheduled_queries_enabled"
    COMPUTE_DOCKS_ENABLED = "compute_docks_enabled"
    MODEL_CATALOG_ENABLED = "model_catalog_enabled"
    NEXTFLOW_ENABLED = "nextflow_enabled"
    VIRTUAL_MACHINES_ENABLED = "virtual_machines_enabled"
    DECISION_MODELS_ENABLED = "decision_models_enabled"
    OBJECT_STORAGE_ENABLED = "object_storage_enabled"
    SQL_ENGINE_ENABLED = "sql_engine_enabled"
    TINY_QUERY_ENABLED = "tiny_query_enabled"
    DASHBOARDS_ENABLED = "dashboards_enabled"
    PIPELINES_ENABLED = "pipelines_enabled"
    CONTAINER_APPS_ENABLED = "container_apps_enabled"
    REGISTRY_ENABLED = "registry_enabled"
    MANAGED_POSTGRESQL_ENABLED = "managed_postgresql_enabled"
    KV_CACHE_ENABLED = "kv_cache_enabled"
    DEV_WORKSTATIONS_ENABLED = "dev_workstations_enabled"
    SOURCE_CONTROL_ENABLED = "source_control_enabled"
    AI_GATEWAY_ENABLED = "ai_gateway_enabled"
    RABBITMQ_ENABLED = "rabbitmq_enabled"
    RED_TEAM_ENABLED = "red_team_enabled"
    HELM_CONVERSION_ENABLED = "helm_conversion_enabled"
    SFTP_ENABLED = "sftp_enabled"
    VIRTUAL_DESKTOPS_ENABLED = "virtual_desktops_enabled"
    TRANSCRIPTION_MODELS_ENABLED = "transcription_models_enabled"
    ARGOCD_ENABLED = "argocd_enabled"
    YGGDRASIL_ENABLED = "yggdrasil_enabled"
    USER_POOLS_ENABLED = "user_pools_enabled"
    LLM_ASYNC_ENABLED = "llm_async_enabled"


OrgFeatureLiteral: t.TypeAlias = t.Literal[
    "airflow_enabled",
    "sapience_agent_enabled",
    "sapience_resources_enabled",
    "ontology_enabled",
    "alerting_enabled",
    "model_serving_enabled",
    "ci_farm_enabled",
    "kafka_enabled",
    "scheduled_queries_enabled",
    "compute_docks_enabled",
    "model_catalog_enabled",
    "nextflow_enabled",
    "virtual_machines_enabled",
    "decision_models_enabled",
    "object_storage_enabled",
    "sql_engine_enabled",
    "tiny_query_enabled",
    "dashboards_enabled",
    "pipelines_enabled",
    "container_apps_enabled",
    "registry_enabled",
    "managed_postgresql_enabled",
    "kv_cache_enabled",
    "dev_workstations_enabled",
    "source_control_enabled",
    "ai_gateway_enabled",
    "rabbitmq_enabled",
    "red_team_enabled",
    "helm_conversion_enabled",
    "sftp_enabled",
    "virtual_desktops_enabled",
    "transcription_models_enabled",
    "argocd_enabled",
    "yggdrasil_enabled",
    "user_pools_enabled",
    "llm_async_enabled",
]
"""The values of :class:`OrgFeature`, which arguments take as plain strings too."""
