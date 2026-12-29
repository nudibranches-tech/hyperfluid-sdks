# this file is @generated
"""Flink sql sessions API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ExecuteFlinkSqlStatementRequest,
    ExecuteFlinkSqlStatementResponse,
    FlinkSqlResultsResponse,
    OpenFlinkSqlSessionResponse,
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
    serialize_query_params,
)

if t.TYPE_CHECKING:
    pass


class AsyncFlinkSqlSessions(ApiBaseAsync):
    """Flink sql sessions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFlinkSqlSessionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFlinkSqlSessionsWithRawResponse(self)

    async def create(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OpenFlinkSqlSessionResponse:
        """`POST /api/v1/flink-deployments/{deployment_id}/sql/sessions`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/flink-deployments/{deployment_id}/sql/sessions",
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
        return decode_response(response, OpenFlinkSqlSessionResponse)

    async def close(
        self,
        deployment_id: UUID,
        session_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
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

    async def list_operation_results(
        self,
        deployment_id: UUID,
        session_id: UUID,
        operation_id: UUID,
        *,
        token: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkSqlResultsResponse:
        """`GET /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results`.

        :param token: The `next_token` of the previous page; absent for the first."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
                    "operation_id": encode_path_param(
                        "operation_id", operation_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "token": token,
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
        return decode_response(response, FlinkSqlResultsResponse)

    async def create_statement(
        self,
        deployment_id: UUID,
        session_id: UUID,
        *,
        statement: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ExecuteFlinkSqlStatementResponse:
        """`POST /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements`.

        :param statement: One SQL statement, at most 64 KiB."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ExecuteFlinkSqlStatementRequest(
                        statement=statement,
                    ),
                    ExecuteFlinkSqlStatementRequest,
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
        return decode_response(response, ExecuteFlinkSqlStatementResponse)


class AsyncFlinkSqlSessionsWithRawResponse:
    """The methods of :class:`AsyncFlinkSqlSessions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFlinkSqlSessions) -> None:
        self.create = async_to_raw_response_wrapper(resource.create)
        self.close = async_to_raw_response_wrapper(resource.close)
        self.list_operation_results = async_to_raw_response_wrapper(
            resource.list_operation_results
        )
        self.create_statement = async_to_raw_response_wrapper(resource.create_statement)


class FlinkSqlSessions(ApiBaseSync):
    """Flink sql sessions API."""

    @property
    def with_raw_response(self) -> FlinkSqlSessionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FlinkSqlSessionsWithRawResponse(self)

    def create(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OpenFlinkSqlSessionResponse:
        """`POST /api/v1/flink-deployments/{deployment_id}/sql/sessions`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/flink-deployments/{deployment_id}/sql/sessions",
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
        return decode_response(response, OpenFlinkSqlSessionResponse)

    def close(
        self,
        deployment_id: UUID,
        session_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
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

    def list_operation_results(
        self,
        deployment_id: UUID,
        session_id: UUID,
        operation_id: UUID,
        *,
        token: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkSqlResultsResponse:
        """`GET /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results`.

        :param token: The `next_token` of the previous page; absent for the first."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
                    "operation_id": encode_path_param(
                        "operation_id", operation_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "token": token,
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
        return decode_response(response, FlinkSqlResultsResponse)

    def create_statement(
        self,
        deployment_id: UUID,
        session_id: UUID,
        *,
        statement: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ExecuteFlinkSqlStatementResponse:
        """`POST /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements`.

        :param statement: One SQL statement, at most 64 KiB."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ExecuteFlinkSqlStatementRequest(
                        statement=statement,
                    ),
                    ExecuteFlinkSqlStatementRequest,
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
        return decode_response(response, ExecuteFlinkSqlStatementResponse)


class FlinkSqlSessionsWithRawResponse:
    """The methods of :class:`FlinkSqlSessions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FlinkSqlSessions) -> None:
        self.create = to_raw_response_wrapper(resource.create)
        self.close = to_raw_response_wrapper(resource.close)
        self.list_operation_results = to_raw_response_wrapper(
            resource.list_operation_results
        )
        self.create_statement = to_raw_response_wrapper(resource.create_statement)
