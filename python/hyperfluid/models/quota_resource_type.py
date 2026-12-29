# this file is @generated
import typing as t

from ..serialization import StrEnum


class QuotaResourceType(StrEnum):
    """The values of `QuotaResourceType`; others are kept as received."""

    HARBOR = "harbor"
    DATA_DOCK = "data_dock"
    PIPELINE = "pipeline"
    MODEL_SERVING = "model_serving"
    USER = "user"
    API_KEY = "api_key"
    SERVICE_ACCOUNT = "service_account"
    KAFKA_SERVICE = "kafka_service"
    NEXTFLOW_ENVIRONMENT = "nextflow_environment"
    VIRTUAL_MACHINE = "virtual_machine"
    KAFKA_CLIENT = "kafka_client"
    STREAM_CONNECTOR = "stream_connector"
    KAFKA_REPLICATION = "kafka_replication"
    FLINK_DEPLOYMENT = "flink_deployment"
    KAFKA_GATEWAY_PORT = "kafka_gateway_port"


QuotaResourceTypeLiteral: t.TypeAlias = t.Literal[
    "harbor",
    "data_dock",
    "pipeline",
    "model_serving",
    "user",
    "api_key",
    "service_account",
    "kafka_service",
    "nextflow_environment",
    "virtual_machine",
    "kafka_client",
    "stream_connector",
    "kafka_replication",
    "flink_deployment",
    "kafka_gateway_port",
]
"""The values of :class:`QuotaResourceType`, which arguments take as plain strings too."""
