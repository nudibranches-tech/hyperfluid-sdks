# this file is @generated
"""Flink savepoints API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    FlinkHfDeploymentResponse,
    FlinkHfSavepointResponse,
    FlinkHfSavepointsPage,
    FlinkSavepointFormatDto,
    FlinkSavepointFormatDtoLiteral,
    RestoreFlinkHfDeploymentRequest,
    TriggerFlinkHfSavepointRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncFlinkSavepointsListFlinkDeploymentSavepointsPage,
    FlinkSavepointsListFlinkDeploymentSavepointsPage,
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
    pass


class AsyncFlinkSavepoints(ApiBaseAsync):
    """Flink savepoints API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFlinkSavepointsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFlinkSavepointsWithRawResponse(self)

    async def restore_flink_deployment(
        self,
        deployment_id: UUID,
        *,
        savepoint_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfDeploymentResponse:
        """`POST /api/v1/flink-deployments/{deployment_id}/restore`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/flink-deployments/{deployment_id}/restore",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RestoreFlinkHfDeploymentRequest(
                        savepoint_id=savepoint_id,
                    ),
                    RestoreFlinkHfDeploymentRequest,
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

    def list_flink_deployment_savepoints(
        self,
        deployment_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        FlinkHfSavepointResponse, AsyncFlinkSavepointsListFlinkDeploymentSavepointsPage
    ]:
        """`GET /api/v1/flink-deployments/{deployment_id}/savepoints`: the first page, iterate it for every item."""

        async def fetch(page_param: int | None) -> FlinkHfSavepointsPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/flink-deployments/{deployment_id}/savepoints",
                    path_params={
                        "deployment_id": encode_path_param(
                            "deployment_id", deployment_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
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
            return decode_response(response, FlinkHfSavepointsPage)

        paging = PagePaging[FlinkHfSavepointsPage, FlinkHfSavepointResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncFlinkSavepointsListFlinkDeploymentSavepointsPage._first(
                fetch, page, paging
            )
        )

    async def create_flink_deployment_savepoint(
        self,
        deployment_id: UUID,
        *,
        format: FlinkSavepointFormatDto
        | FlinkSavepointFormatDtoLiteral
        | None
        | Unset = UNSET,
        name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfSavepointResponse:
        """`POST /api/v1/flink-deployments/{deployment_id}/savepoints`.

        :param name: A label for the savepoint, at most 63 characters."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/flink-deployments/{deployment_id}/savepoints",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TriggerFlinkHfSavepointRequest(
                        format=format,
                        name=name,
                    ),
                    TriggerFlinkHfSavepointRequest,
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
        return decode_response(response, FlinkHfSavepointResponse)

    async def delete(
        self,
        savepoint_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/flink-savepoints/{savepoint_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/flink-savepoints/{savepoint_id}",
                path_params={
                    "savepoint_id": encode_path_param(
                        "savepoint_id", savepoint_id, "simple", False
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


class AsyncFlinkSavepointsWithRawResponse:
    """The methods of :class:`AsyncFlinkSavepoints`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFlinkSavepoints) -> None:
        self.restore_flink_deployment = async_to_raw_response_wrapper(
            resource.restore_flink_deployment
        )
        self.list_flink_deployment_savepoints = async_to_raw_response_wrapper(
            resource.list_flink_deployment_savepoints
        )
        self.create_flink_deployment_savepoint = async_to_raw_response_wrapper(
            resource.create_flink_deployment_savepoint
        )
        self.delete = async_to_raw_response_wrapper(resource.delete)


class FlinkSavepoints(ApiBaseSync):
    """Flink savepoints API."""

    @property
    def with_raw_response(self) -> FlinkSavepointsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FlinkSavepointsWithRawResponse(self)

    def restore_flink_deployment(
        self,
        deployment_id: UUID,
        *,
        savepoint_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfDeploymentResponse:
        """`POST /api/v1/flink-deployments/{deployment_id}/restore`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/flink-deployments/{deployment_id}/restore",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RestoreFlinkHfDeploymentRequest(
                        savepoint_id=savepoint_id,
                    ),
                    RestoreFlinkHfDeploymentRequest,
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

    def list_flink_deployment_savepoints(
        self,
        deployment_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkSavepointsListFlinkDeploymentSavepointsPage:
        """`GET /api/v1/flink-deployments/{deployment_id}/savepoints`: the first page, iterate it for every item."""

        def fetch(page_param: int | None) -> FlinkHfSavepointsPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/flink-deployments/{deployment_id}/savepoints",
                    path_params={
                        "deployment_id": encode_path_param(
                            "deployment_id", deployment_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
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
            return decode_response(response, FlinkHfSavepointsPage)

        paging = PagePaging[FlinkHfSavepointsPage, FlinkHfSavepointResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return FlinkSavepointsListFlinkDeploymentSavepointsPage._first(
            fetch, page, paging
        )

    def create_flink_deployment_savepoint(
        self,
        deployment_id: UUID,
        *,
        format: FlinkSavepointFormatDto
        | FlinkSavepointFormatDtoLiteral
        | None
        | Unset = UNSET,
        name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfSavepointResponse:
        """`POST /api/v1/flink-deployments/{deployment_id}/savepoints`.

        :param name: A label for the savepoint, at most 63 characters."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/flink-deployments/{deployment_id}/savepoints",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TriggerFlinkHfSavepointRequest(
                        format=format,
                        name=name,
                    ),
                    TriggerFlinkHfSavepointRequest,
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
        return decode_response(response, FlinkHfSavepointResponse)

    def delete(
        self,
        savepoint_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/flink-savepoints/{savepoint_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/flink-savepoints/{savepoint_id}",
                path_params={
                    "savepoint_id": encode_path_param(
                        "savepoint_id", savepoint_id, "simple", False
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


class FlinkSavepointsWithRawResponse:
    """The methods of :class:`FlinkSavepoints`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FlinkSavepoints) -> None:
        self.restore_flink_deployment = to_raw_response_wrapper(
            resource.restore_flink_deployment
        )
        self.list_flink_deployment_savepoints = to_raw_response_wrapper(
            resource.list_flink_deployment_savepoints
        )
        self.create_flink_deployment_savepoint = to_raw_response_wrapper(
            resource.create_flink_deployment_savepoint
        )
        self.delete = to_raw_response_wrapper(resource.delete)
