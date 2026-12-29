# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .flink_autoscaler_dto import FlinkAutoscalerDto, FlinkAutoscalerDtoParam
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
class UpdateFlinkHfDeploymentRequest(BaseModel):
    """A change to a deployment. Every field that is present replaces the stored one, and an
    explicit `null` on `autoscaler` or `savepoints` removes it; `mode`,
    the Flink version and the image cannot change (a new version goes through the
    `upgrade_version` action, H32)."""

    autoscaler: FlinkAutoscalerDto | FlinkAutoscalerDtoParam | None | Unset = UNSET

    iceberg_catalogs: (
        t.Sequence[FlinkIcebergCatalogDto | FlinkIcebergCatalogDtoParam] | None | Unset
    ) = UNSET

    job: FlinkJobDto | FlinkJobDtoParam | None | Unset = UNSET

    job_manager: FlinkResourcesDto | FlinkResourcesDtoParam | None | Unset = UNSET

    kafka_clients: (
        t.Sequence[FlinkKafkaClientDto | FlinkKafkaClientDtoParam] | None | Unset
    ) = UNSET

    postgres: t.Sequence[FlinkPostgresDto | FlinkPostgresDtoParam] | None | Unset = (
        UNSET
    )

    savepoints: (
        FlinkSavepointPolicyDto | FlinkSavepointPolicyDtoParam | None | Unset
    ) = UNSET

    task_manager: FlinkTaskManagerDto | FlinkTaskManagerDtoParam | None | Unset = UNSET


class UpdateFlinkHfDeploymentRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateFlinkHfDeploymentRequest` as a dict, keyed by its JSON names: methods take either."""

    autoscaler: FlinkAutoscalerDto | FlinkAutoscalerDtoParam | None

    iceberg_catalogs: (
        t.Sequence[FlinkIcebergCatalogDto | FlinkIcebergCatalogDtoParam] | None
    )

    job: FlinkJobDto | FlinkJobDtoParam | None

    job_manager: FlinkResourcesDto | FlinkResourcesDtoParam | None

    kafka_clients: t.Sequence[FlinkKafkaClientDto | FlinkKafkaClientDtoParam] | None

    postgres: t.Sequence[FlinkPostgresDto | FlinkPostgresDtoParam] | None

    savepoints: FlinkSavepointPolicyDto | FlinkSavepointPolicyDtoParam | None

    task_manager: FlinkTaskManagerDto | FlinkTaskManagerDtoParam | None
