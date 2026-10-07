# this file is @generated
import typing as t

from ..serialization import StrEnum


class ConsoleConfigFeatureFlag(StrEnum):
    """The values of `ConsoleConfigFeatureFlag`; others are kept as received."""

    SHOW_DEMO_BANNER = "show_demo_banner"
    VAUBAN_PREVIEW = "vauban_preview"
    DAGSTER_ENABLED = "dagster_enabled"
    AIRFLOW_ENABLED = "airflow_enabled"
    SHOW_MARKETING = "show_marketing"
    SAPIENCE_AGENT_ENABLED = "sapience_agent_enabled"
    SAPIENCE_RESOURCES_ENABLED = "sapience_resources_enabled"
    ONTOLOGY_ENABLED = "ontology_enabled"
    ALERTING_ENABLED = "alerting_enabled"
    MODEL_SERVING_ENABLED = "model_serving_enabled"
    CI_FARM_ENABLED = "ci_farm_enabled"
    KAFKA_ENABLED = "kafka_enabled"
    SCHEDULED_QUERIES_ENABLED = "scheduled_queries_enabled"
    COMPUTE_DOCKS_ENABLED = "compute_docks_enabled"
    NEXTFLOW_ENABLED = "nextflow_enabled"
    MODEL_CATALOG_ENABLED = "model_catalog_enabled"


ConsoleConfigFeatureFlagLiteral: t.TypeAlias = t.Literal[
    "show_demo_banner",
    "vauban_preview",
    "dagster_enabled",
    "airflow_enabled",
    "show_marketing",
    "sapience_agent_enabled",
    "sapience_resources_enabled",
    "ontology_enabled",
    "alerting_enabled",
    "model_serving_enabled",
    "ci_farm_enabled",
    "kafka_enabled",
    "scheduled_queries_enabled",
    "compute_docks_enabled",
    "nextflow_enabled",
    "model_catalog_enabled",
]
"""The values of :class:`ConsoleConfigFeatureFlag`, which arguments take as plain strings too."""
