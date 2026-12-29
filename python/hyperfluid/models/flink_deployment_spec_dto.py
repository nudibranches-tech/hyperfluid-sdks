# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flink_autoscaler_dto import FlinkAutoscalerDto
    from .flink_deployment_mode_dto import FlinkDeploymentModeDto
    from .flink_iceberg_catalog_dto import FlinkIcebergCatalogDto
    from .flink_job_dto import FlinkJobDto
    from .flink_kafka_client_dto import FlinkKafkaClientDto
    from .flink_postgres_dto import FlinkPostgresDto
    from .flink_resources_dto import FlinkResourcesDto
    from .flink_savepoint_policy_dto import FlinkSavepointPolicyDto
    from .flink_task_manager_dto import FlinkTaskManagerDto


@dataclasses.dataclass(kw_only=True)
class FlinkDeploymentSpecDto(BaseModel):
    """What a deployment asks for. Stored verbatim as the row's `spec`."""

    job_manager: FlinkResourcesDto

    mode: FlinkDeploymentModeDto

    task_manager: FlinkTaskManagerDto

    autoscaler: FlinkAutoscalerDto | None = None

    flink_version: str | None = None
    """A Flink version (`v2_2`). Absent: the platform's, resolved by the platform and then
    kept for the life of the deployment."""

    iceberg_catalogs: list[FlinkIcebergCatalogDto] | None = None

    image: str | None = None
    """Needs `flink_version`. Absent: the platform's image of the version."""

    job: FlinkJobDto | None = None

    kafka_clients: list[FlinkKafkaClientDto] | None = None

    postgres: list[FlinkPostgresDto] | None = None

    savepoints: FlinkSavepointPolicyDto | None = None

    sql_gateway: bool | None = None
    """A `session` deployment only."""
