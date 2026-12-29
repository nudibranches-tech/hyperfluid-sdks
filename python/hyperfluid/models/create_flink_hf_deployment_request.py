# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .flink_autoscaler_dto import FlinkAutoscalerDto, FlinkAutoscalerDtoParam
    from .flink_deployment_mode_dto import (
        FlinkDeploymentModeDto,
        FlinkDeploymentModeDtoLiteral,
    )
    from .flink_iceberg_catalog_dto import (
        FlinkIcebergCatalogDto,
        FlinkIcebergCatalogDtoParam,
    )
    from .flink_job_dto import FlinkJobDto, FlinkJobDtoParam
    from .flink_kafka_client_dto import FlinkKafkaClientDto, FlinkKafkaClientDtoParam
    from .flink_postgres_dto import FlinkPostgresDto, FlinkPostgresDtoParam
    from .flink_resources_dto import FlinkResourcesDto, FlinkResourcesDtoParam
    from .flink_savepoint_policy_dto import (
        FlinkSavepointPolicyDto,
        FlinkSavepointPolicyDtoParam,
    )
    from .flink_task_manager_dto import FlinkTaskManagerDto, FlinkTaskManagerDtoParam


@dataclasses.dataclass(kw_only=True)
class CreateFlinkHfDeploymentRequest(BaseModel):
    """The `CreateFlinkHfDeploymentRequest` object."""

    job_manager: FlinkResourcesDto | FlinkResourcesDtoParam

    mode: FlinkDeploymentModeDto | FlinkDeploymentModeDtoLiteral

    task_manager: FlinkTaskManagerDto | FlinkTaskManagerDtoParam

    name: str
    """Lowercase letters, digits and `-`, at most 40 characters; may not start with `hf-`."""

    autoscaler: FlinkAutoscalerDto | FlinkAutoscalerDtoParam | None | Unset = UNSET

    flink_version: str | None | Unset = UNSET
    """A Flink version (`v2_2`). Absent: the platform's, resolved by the platform and then
    kept for the life of the deployment."""

    iceberg_catalogs: (
        t.Sequence[FlinkIcebergCatalogDto | FlinkIcebergCatalogDtoParam] | None
    ) = None

    image: str | None | Unset = UNSET
    """Needs `flink_version`. Absent: the platform's image of the version."""

    job: FlinkJobDto | FlinkJobDtoParam | None | Unset = UNSET

    kafka_clients: t.Sequence[FlinkKafkaClientDto | FlinkKafkaClientDtoParam] | None = (
        None
    )

    postgres: t.Sequence[FlinkPostgresDto | FlinkPostgresDtoParam] | None = None

    savepoints: (
        FlinkSavepointPolicyDto | FlinkSavepointPolicyDtoParam | None | Unset
    ) = UNSET

    sql_gateway: bool | None | Unset = UNSET
    """A `session` deployment only."""


class _CreateFlinkHfDeploymentRequestParamRequired(t.TypedDict):
    job_manager: FlinkResourcesDto | FlinkResourcesDtoParam

    mode: FlinkDeploymentModeDto | FlinkDeploymentModeDtoLiteral

    task_manager: FlinkTaskManagerDto | FlinkTaskManagerDtoParam

    name: str
    """Lowercase letters, digits and `-`, at most 40 characters; may not start with `hf-`."""


class CreateFlinkHfDeploymentRequestParam(
    _CreateFlinkHfDeploymentRequestParamRequired, total=False
):
    """The JSON of :class:`CreateFlinkHfDeploymentRequest` as a dict, keyed by its JSON names: methods take either."""

    autoscaler: FlinkAutoscalerDto | FlinkAutoscalerDtoParam | None

    flink_version: str | None
    """A Flink version (`v2_2`). Absent: the platform's, resolved by the platform and then
    kept for the life of the deployment."""

    iceberg_catalogs: t.Sequence[FlinkIcebergCatalogDto | FlinkIcebergCatalogDtoParam]

    image: str | None
    """Needs `flink_version`. Absent: the platform's image of the version."""

    job: FlinkJobDto | FlinkJobDtoParam | None

    kafka_clients: t.Sequence[FlinkKafkaClientDto | FlinkKafkaClientDtoParam]

    postgres: t.Sequence[FlinkPostgresDto | FlinkPostgresDtoParam]

    savepoints: FlinkSavepointPolicyDto | FlinkSavepointPolicyDtoParam | None

    sql_gateway: bool | None
    """A `session` deployment only."""
