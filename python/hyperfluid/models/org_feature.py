# this file is @generated
import typing as t

from ..serialization import StrEnum


class OrgFeature(StrEnum):
    """The per-org sellable feature entitlements.

    Every variant maps 1:1 onto a [`ConsoleConfigFeatureFlag`] variant — the
    deployment-wide Helm flag stays the kill switch and the org entitlement
    decides within it (`effective = global AND org`). Deployment-posture flags
    (`ShowMarketing`, `ShowDemoBanner`, `VaubanPreview`) deliberately have no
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
    CONTAINER_COMMAND_OVERRIDE_ENABLED = "container_command_override_enabled"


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
    "container_command_override_enabled",
]
"""The values of :class:`OrgFeature`, which arguments take as plain strings too."""
