# this file is @generated
"""Flink sql API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DeployFlinkSqlJobRequest,
    FlinkHfDeploymentResponse,
    FlinkSqlCatalogsResponse,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)
from .flink_sql_sessions import (
    AsyncFlinkSqlSessions,
    AsyncFlinkSqlSessionsWithRawResponse,
    FlinkSqlSessions,
    FlinkSqlSessionsWithRawResponse,
)

if t.TYPE_CHECKING:
    pass


class AsyncFlinkSql(ApiBaseAsync):
    """Flink sql API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFlinkSqlWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFlinkSqlWithRawResponse(self)

    @functools.cached_property
    def sessions(self) -> AsyncFlinkSqlSessions:
        """The sessions API."""
        return AsyncFlinkSqlSessions(self._cfg, self._httpx_client)

    async def list_flink_deployment_sql_catalogs(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkSqlCatalogsResponse:
        """`GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/sql/catalogs",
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
        return decode_response(response, FlinkSqlCatalogsResponse)

    async def sql_deploy_flink_deployment(
        self,
        deployment_id: UUID,
        *,
        name: str,
        parallelism: int,
        statement: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfDeploymentResponse:
        """`POST /api/v1/flink-deployments/{deployment_id}/sql/deploy`.

        :param name: The new deployment's name (same rules as a deployment's).
        :param statement: One `INSERT INTO` statement, at most 64 KiB, validated by the gateway's `EXPLAIN`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/flink-deployments/{deployment_id}/sql/deploy",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DeployFlinkSqlJobRequest(
                        name=name,
                        parallelism=parallelism,
                        statement=statement,
                    ),
                    DeployFlinkSqlJobRequest,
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


class AsyncFlinkSqlWithRawResponse:
    """The methods of :class:`AsyncFlinkSql`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFlinkSql) -> None:
        self._resource = resource
        self.list_flink_deployment_sql_catalogs = async_to_raw_response_wrapper(
            resource.list_flink_deployment_sql_catalogs
        )
        self.sql_deploy_flink_deployment = async_to_raw_response_wrapper(
            resource.sql_deploy_flink_deployment
        )

    @property
    def sessions(self) -> AsyncFlinkSqlSessionsWithRawResponse:
        """The sessions API."""
        return AsyncFlinkSqlSessionsWithRawResponse(self._resource.sessions)


class FlinkSql(ApiBaseSync):
    """Flink sql API."""

    @property
    def with_raw_response(self) -> FlinkSqlWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FlinkSqlWithRawResponse(self)

    @functools.cached_property
    def sessions(self) -> FlinkSqlSessions:
        """The sessions API."""
        return FlinkSqlSessions(self._cfg, self._httpx_client)

    def list_flink_deployment_sql_catalogs(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkSqlCatalogsResponse:
        """`GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/sql/catalogs",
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
        return decode_response(response, FlinkSqlCatalogsResponse)

    def sql_deploy_flink_deployment(
        self,
        deployment_id: UUID,
        *,
        name: str,
        parallelism: int,
        statement: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkHfDeploymentResponse:
        """`POST /api/v1/flink-deployments/{deployment_id}/sql/deploy`.

        :param name: The new deployment's name (same rules as a deployment's).
        :param statement: One `INSERT INTO` statement, at most 64 KiB, validated by the gateway's `EXPLAIN`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/flink-deployments/{deployment_id}/sql/deploy",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DeployFlinkSqlJobRequest(
                        name=name,
                        parallelism=parallelism,
                        statement=statement,
                    ),
                    DeployFlinkSqlJobRequest,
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


class FlinkSqlWithRawResponse:
    """The methods of :class:`FlinkSql`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FlinkSql) -> None:
        self._resource = resource
        self.list_flink_deployment_sql_catalogs = to_raw_response_wrapper(
            resource.list_flink_deployment_sql_catalogs
        )
        self.sql_deploy_flink_deployment = to_raw_response_wrapper(
            resource.sql_deploy_flink_deployment
        )

    @property
    def sessions(self) -> FlinkSqlSessionsWithRawResponse:
        """The sessions API."""
        return FlinkSqlSessionsWithRawResponse(self._resource.sessions)
