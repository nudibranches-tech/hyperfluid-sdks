# this file is @generated
"""Flink deployments API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateFlinkHfDeploymentRequest,
    FlinkAutoscalerDto,
    FlinkDeploymentAction,
    FlinkDeploymentActionLiteral,
    FlinkDeploymentActionRequest,
    FlinkDeploymentModeDto,
    FlinkDeploymentModeDtoLiteral,
    FlinkHfDeploymentResponse,
    FlinkHfDeploymentsPage,
    FlinkIcebergCatalogDto,
    FlinkJobDto,
    FlinkKafkaClientDto,
    FlinkPostgresDto,
    FlinkResourcesDto,
    FlinkSavepointPolicyDto,
    FlinkTaskManagerDto,
    UpdateFlinkHfDeploymentRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncFlinkDeploymentsListPage,
    FlinkDeploymentsListPage,
)
from ._pagination import (
    AsyncPaginator,
    PagePaging,
)
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)

if t.TYPE_CHECKING:
    from ..models import (
        FlinkAutoscalerDtoParam,
        FlinkIcebergCatalogDtoParam,
        FlinkJobDtoParam,
        FlinkKafkaClientDtoParam,
        FlinkPostgresDtoParam,
        FlinkResourcesDtoParam,
        FlinkSavepointPolicyDtoParam,
        FlinkTaskManagerDtoParam,
    )


class AsyncFlinkDeployments(ApiBaseAsync):
    """Flink deployments API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFlinkDeploymentsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFlinkDeploymentsWithRawResponse(self)

    async def retrieve(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfDeploymentResponse:
        """`GET /api/v1/flink-deployments/{deployment_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, FlinkHfDeploymentResponse)

    async def delete(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/flink-deployments/{deployment_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/flink-deployments/{deployment_id}",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def update(
        self,
        deployment_id: UUID,
        *,
        autoscaler: FlinkAutoscalerDto | FlinkAutoscalerDtoParam | None | Unset = UNSET,
        iceberg_catalogs: t.Sequence[
            FlinkIcebergCatalogDto | FlinkIcebergCatalogDtoParam
        ]
        | None
        | Unset = UNSET,
        job: FlinkJobDto | FlinkJobDtoParam | None | Unset = UNSET,
        job_manager: FlinkResourcesDto | FlinkResourcesDtoParam | None | Unset = UNSET,
        kafka_clients: t.Sequence[FlinkKafkaClientDto | FlinkKafkaClientDtoParam]
        | None
        | Unset = UNSET,
        postgres: t.Sequence[FlinkPostgresDto | FlinkPostgresDtoParam]
        | None
        | Unset = UNSET,
        savepoints: FlinkSavepointPolicyDto
        | FlinkSavepointPolicyDtoParam
        | None
        | Unset = UNSET,
        task_manager: FlinkTaskManagerDto
        | FlinkTaskManagerDtoParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfDeploymentResponse:
        """`PATCH /api/v1/flink-deployments/{deployment_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/flink-deployments/{deployment_id}",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateFlinkHfDeploymentRequest(
                        autoscaler=autoscaler,
                        iceberg_catalogs=iceberg_catalogs,
                        job=job,
                        job_manager=job_manager,
                        kafka_clients=kafka_clients,
                        postgres=postgres,
                        savepoints=savepoints,
                        task_manager=task_manager,
                    ),
                    UpdateFlinkHfDeploymentRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, FlinkHfDeploymentResponse)

    async def create_action(
        self,
        deployment_id: UUID,
        *,
        action: FlinkDeploymentAction | FlinkDeploymentActionLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfDeploymentResponse:
        """`POST /api/v1/flink-deployments/{deployment_id}/actions`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/flink-deployments/{deployment_id}/actions",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    FlinkDeploymentActionRequest(
                        action=action,
                    ),
                    FlinkDeploymentActionRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, FlinkHfDeploymentResponse)

    def list(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[FlinkHfDeploymentResponse, AsyncFlinkDeploymentsListPage]:
        """`GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments`: the first page, iterate it for every item."""

        async def fetch(page_param: int | None) -> FlinkHfDeploymentsPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments",
                    path_params={
                        "org_id": encode_path_param("org_id", org_id, "simple", False),
                        "harbor_id": encode_path_param(
                            "harbor_id", harbor_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "search": search,
                        },
                    ),
                    error_types={
                        "default": _models.ApiErrorBody,
                    },
                    extra_headers=extra_headers,
                    extra_query=extra_query,
                    extra_body=extra_body,
                    timeout=timeout,
                    max_retries=max_retries,
                )
            )
            return decode_response(response, FlinkHfDeploymentsPage)

        paging = PagePaging[FlinkHfDeploymentsPage, FlinkHfDeploymentResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncFlinkDeploymentsListPage._first(fetch, page, paging)
        )

    async def create(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        job_manager: FlinkResourcesDto | FlinkResourcesDtoParam,
        mode: FlinkDeploymentModeDto | FlinkDeploymentModeDtoLiteral,
        task_manager: FlinkTaskManagerDto | FlinkTaskManagerDtoParam,
        name: str,
        autoscaler: FlinkAutoscalerDto | FlinkAutoscalerDtoParam | None | Unset = UNSET,
        flink_version: str | None | Unset = UNSET,
        iceberg_catalogs: t.Sequence[
            FlinkIcebergCatalogDto | FlinkIcebergCatalogDtoParam
        ]
        | None = None,
        image: str | None | Unset = UNSET,
        job: FlinkJobDto | FlinkJobDtoParam | None | Unset = UNSET,
        kafka_clients: t.Sequence[FlinkKafkaClientDto | FlinkKafkaClientDtoParam]
        | None = None,
        postgres: t.Sequence[FlinkPostgresDto | FlinkPostgresDtoParam] | None = None,
        savepoints: FlinkSavepointPolicyDto
        | FlinkSavepointPolicyDtoParam
        | None
        | Unset = UNSET,
        sql_gateway: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfDeploymentResponse:
        """`POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments`.

        :param flink_version: A Flink version (`v2_2`). Absent: the platform's, resolved by the platform and then kept for the life of the deployment.
        :param image: Needs `flink_version`. Absent: the platform's image of the version.
        :param sql_gateway: A `session` deployment only.
        :param name: Lowercase letters, digits and `-`, at most 40 characters; may not start with `hf-`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateFlinkHfDeploymentRequest(
                        autoscaler=autoscaler,
                        flink_version=flink_version,
                        iceberg_catalogs=iceberg_catalogs,
                        image=image,
                        job=job,
                        job_manager=job_manager,
                        kafka_clients=kafka_clients,
                        mode=mode,
                        postgres=postgres,
                        savepoints=savepoints,
                        sql_gateway=sql_gateway,
                        task_manager=task_manager,
                        name=name,
                    ),
                    CreateFlinkHfDeploymentRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, FlinkHfDeploymentResponse)


class AsyncFlinkDeploymentsWithRawResponse:
    """The methods of :class:`AsyncFlinkDeployments`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFlinkDeployments) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.create_action = async_to_raw_response_wrapper(resource.create_action)
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)


class FlinkDeployments(ApiBaseSync):
    """Flink deployments API."""

    @property
    def with_raw_response(self) -> FlinkDeploymentsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FlinkDeploymentsWithRawResponse(self)

    def retrieve(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfDeploymentResponse:
        """`GET /api/v1/flink-deployments/{deployment_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, FlinkHfDeploymentResponse)

    def delete(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/flink-deployments/{deployment_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/flink-deployments/{deployment_id}",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def update(
        self,
        deployment_id: UUID,
        *,
        autoscaler: FlinkAutoscalerDto | FlinkAutoscalerDtoParam | None | Unset = UNSET,
        iceberg_catalogs: t.Sequence[
            FlinkIcebergCatalogDto | FlinkIcebergCatalogDtoParam
        ]
        | None
        | Unset = UNSET,
        job: FlinkJobDto | FlinkJobDtoParam | None | Unset = UNSET,
        job_manager: FlinkResourcesDto | FlinkResourcesDtoParam | None | Unset = UNSET,
        kafka_clients: t.Sequence[FlinkKafkaClientDto | FlinkKafkaClientDtoParam]
        | None
        | Unset = UNSET,
        postgres: t.Sequence[FlinkPostgresDto | FlinkPostgresDtoParam]
        | None
        | Unset = UNSET,
        savepoints: FlinkSavepointPolicyDto
        | FlinkSavepointPolicyDtoParam
        | None
        | Unset = UNSET,
        task_manager: FlinkTaskManagerDto
        | FlinkTaskManagerDtoParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfDeploymentResponse:
        """`PATCH /api/v1/flink-deployments/{deployment_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/flink-deployments/{deployment_id}",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateFlinkHfDeploymentRequest(
                        autoscaler=autoscaler,
                        iceberg_catalogs=iceberg_catalogs,
                        job=job,
                        job_manager=job_manager,
                        kafka_clients=kafka_clients,
                        postgres=postgres,
                        savepoints=savepoints,
                        task_manager=task_manager,
                    ),
                    UpdateFlinkHfDeploymentRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, FlinkHfDeploymentResponse)

    def create_action(
        self,
        deployment_id: UUID,
        *,
        action: FlinkDeploymentAction | FlinkDeploymentActionLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfDeploymentResponse:
        """`POST /api/v1/flink-deployments/{deployment_id}/actions`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/flink-deployments/{deployment_id}/actions",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    FlinkDeploymentActionRequest(
                        action=action,
                    ),
                    FlinkDeploymentActionRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, FlinkHfDeploymentResponse)

    def list(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkDeploymentsListPage:
        """`GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments`: the first page, iterate it for every item."""

        def fetch(page_param: int | None) -> FlinkHfDeploymentsPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments",
                    path_params={
                        "org_id": encode_path_param("org_id", org_id, "simple", False),
                        "harbor_id": encode_path_param(
                            "harbor_id", harbor_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "search": search,
                        },
                    ),
                    error_types={
                        "default": _models.ApiErrorBody,
                    },
                    extra_headers=extra_headers,
                    extra_query=extra_query,
                    extra_body=extra_body,
                    timeout=timeout,
                    max_retries=max_retries,
                )
            )
            return decode_response(response, FlinkHfDeploymentsPage)

        paging = PagePaging[FlinkHfDeploymentsPage, FlinkHfDeploymentResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return FlinkDeploymentsListPage._first(fetch, page, paging)

    def create(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        job_manager: FlinkResourcesDto | FlinkResourcesDtoParam,
        mode: FlinkDeploymentModeDto | FlinkDeploymentModeDtoLiteral,
        task_manager: FlinkTaskManagerDto | FlinkTaskManagerDtoParam,
        name: str,
        autoscaler: FlinkAutoscalerDto | FlinkAutoscalerDtoParam | None | Unset = UNSET,
        flink_version: str | None | Unset = UNSET,
        iceberg_catalogs: t.Sequence[
            FlinkIcebergCatalogDto | FlinkIcebergCatalogDtoParam
        ]
        | None = None,
        image: str | None | Unset = UNSET,
        job: FlinkJobDto | FlinkJobDtoParam | None | Unset = UNSET,
        kafka_clients: t.Sequence[FlinkKafkaClientDto | FlinkKafkaClientDtoParam]
        | None = None,
        postgres: t.Sequence[FlinkPostgresDto | FlinkPostgresDtoParam] | None = None,
        savepoints: FlinkSavepointPolicyDto
        | FlinkSavepointPolicyDtoParam
        | None
        | Unset = UNSET,
        sql_gateway: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfDeploymentResponse:
        """`POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments`.

        :param flink_version: A Flink version (`v2_2`). Absent: the platform's, resolved by the platform and then kept for the life of the deployment.
        :param image: Needs `flink_version`. Absent: the platform's image of the version.
        :param sql_gateway: A `session` deployment only.
        :param name: Lowercase letters, digits and `-`, at most 40 characters; may not start with `hf-`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateFlinkHfDeploymentRequest(
                        autoscaler=autoscaler,
                        flink_version=flink_version,
                        iceberg_catalogs=iceberg_catalogs,
                        image=image,
                        job=job,
                        job_manager=job_manager,
                        kafka_clients=kafka_clients,
                        mode=mode,
                        postgres=postgres,
                        savepoints=savepoints,
                        sql_gateway=sql_gateway,
                        task_manager=task_manager,
                        name=name,
                    ),
                    CreateFlinkHfDeploymentRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, FlinkHfDeploymentResponse)


class FlinkDeploymentsWithRawResponse:
    """The methods of :class:`FlinkDeployments`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FlinkDeployments) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.create_action = to_raw_response_wrapper(resource.create_action)
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
