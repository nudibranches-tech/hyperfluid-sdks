# this file is @generated
import typing as t

from ..serialization import StrEnum


class CustomLimitField(StrEnum):
    """The values of `CustomLimitField`; others are kept as received."""

    MAX_HARBORS = "max_harbors"
    MAX_DATA_DOCKS = "max_data_docks"
    MAX_PIPELINES = "max_pipelines"
    MAX_MODEL_SERVINGS = "max_model_servings"
    MAX_USERS = "max_users"
    MAX_API_KEYS = "max_api_keys"
    MAX_SERVICE_ACCOUNTS = "max_service_accounts"
    MAX_KAFKA_SERVICES = "max_kafka_services"
    MAX_KAFKA_CLIENTS = "max_kafka_clients"
    MAX_STREAM_CONNECTORS = "max_stream_connectors"
    MAX_KAFKA_REPLICATIONS = "max_kafka_replications"
    MAX_FLINK_DEPLOYMENTS = "max_flink_deployments"
    MAX_KAFKA_GATEWAY_PORTS = "max_kafka_gateway_ports"
    MAX_NEXTFLOW_ENVIRONMENTS = "max_nextflow_environments"
    MAX_STORAGE_GB = "max_storage_gb"
    MAX_VCPU = "max_vcpu"
    MAX_RAM_GB = "max_ram_gb"
    MAX_GPUS = "max_gpus"
    MAX_PIPELINE_RUNS_MONTHLY = "max_pipeline_runs_monthly"
    MAX_LLM_TOKENS_MONTHLY = "max_llm_tokens_monthly"
    MAX_LLM_TOKENS_PER_SLOT = "max_llm_tokens_per_slot"
    MAX_LLM_RPM = "max_llm_rpm"
    MAX_LLM_TPM = "max_llm_tpm"
    MAX_API_CALLS_DAILY = "max_api_calls_daily"
    MAX_RED_TEAM_RUNS_MONTHLY = "max_red_team_runs_monthly"


CustomLimitFieldLiteral: t.TypeAlias = t.Literal[
    "max_harbors",
    "max_data_docks",
    "max_pipelines",
    "max_model_servings",
    "max_users",
    "max_api_keys",
    "max_service_accounts",
    "max_kafka_services",
    "max_kafka_clients",
    "max_stream_connectors",
    "max_kafka_replications",
    "max_flink_deployments",
    "max_kafka_gateway_ports",
    "max_nextflow_environments",
    "max_storage_gb",
    "max_vcpu",
    "max_ram_gb",
    "max_gpus",
    "max_pipeline_runs_monthly",
    "max_llm_tokens_monthly",
    "max_llm_tokens_per_slot",
    "max_llm_rpm",
    "max_llm_tpm",
    "max_api_calls_daily",
    "max_red_team_runs_monthly",
]
"""The values of :class:`CustomLimitField`, which arguments take as plain strings too."""
