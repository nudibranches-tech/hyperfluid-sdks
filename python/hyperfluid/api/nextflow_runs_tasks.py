# this file is @generated
"""Nextflow runs tasks API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    NextflowRunTaskResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncEventStream,
    EventStream,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)


class AsyncNextflowRunsTasks(ApiBaseAsync):
    """Nextflow runs tasks API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncNextflowRunsTasksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncNextflowRunsTasksWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[NextflowRunTaskResponse]:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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
        return decode_response(response, list[NextflowRunTaskResponse])

    async def list_logs(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        pod_name: str,
        *,
        tail_lines: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncEventStream:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs`.

        :param tail_lines: Number of tail lines to start from (default: 200)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                    "pod_name": pod_name,
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                    },
                ),
                stream=True,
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
        return AsyncEventStream(response)


class AsyncNextflowRunsTasksWithRawResponse:
    """The methods of :class:`AsyncNextflowRunsTasks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncNextflowRunsTasks) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)


class NextflowRunsTasks(ApiBaseSync):
    """Nextflow runs tasks API."""

    @property
    def with_raw_response(self) -> NextflowRunsTasksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return NextflowRunsTasksWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[NextflowRunTaskResponse]:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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
        return decode_response(response, list[NextflowRunTaskResponse])

    def list_logs(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        pod_name: str,
        *,
        tail_lines: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EventStream:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs`.

        :param tail_lines: Number of tail lines to start from (default: 200)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                    "pod_name": pod_name,
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                    },
                ),
                stream=True,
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
        return EventStream(response)


class NextflowRunsTasksWithRawResponse:
    """The methods of :class:`NextflowRunsTasks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: NextflowRunsTasks) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.list_logs = to_raw_response_wrapper(resource.list_logs)
