# this file is @generated
"""Flink jobs API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    FlinkCheckpointsResponse,
    FlinkJobGraph,
    FlinkJobResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)


class AsyncFlinkJobs(ApiBaseAsync):
    """Flink jobs API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFlinkJobsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFlinkJobsWithRawResponse(self)

    async def retrieve_flink_deployment_job(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkJobResponse:
        """`GET /api/v1/flink-deployments/{deployment_id}/job`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/job",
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
        return decode_response(response, FlinkJobResponse)

    async def list_flink_deployment_job_checkpoints(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkCheckpointsResponse:
        """`GET /api/v1/flink-deployments/{deployment_id}/job/checkpoints`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/job/checkpoints",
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
        return decode_response(response, FlinkCheckpointsResponse)

    async def retrieve_flink_deployment_job_graph(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkJobGraph:
        """`GET /api/v1/flink-deployments/{deployment_id}/job/graph`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/job/graph",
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
        return decode_response(response, FlinkJobGraph)


class AsyncFlinkJobsWithRawResponse:
    """The methods of :class:`AsyncFlinkJobs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFlinkJobs) -> None:
        self.retrieve_flink_deployment_job = async_to_raw_response_wrapper(
            resource.retrieve_flink_deployment_job
        )
        self.list_flink_deployment_job_checkpoints = async_to_raw_response_wrapper(
            resource.list_flink_deployment_job_checkpoints
        )
        self.retrieve_flink_deployment_job_graph = async_to_raw_response_wrapper(
            resource.retrieve_flink_deployment_job_graph
        )


class FlinkJobs(ApiBaseSync):
    """Flink jobs API."""

    @property
    def with_raw_response(self) -> FlinkJobsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FlinkJobsWithRawResponse(self)

    def retrieve_flink_deployment_job(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkJobResponse:
        """`GET /api/v1/flink-deployments/{deployment_id}/job`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/job",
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
        return decode_response(response, FlinkJobResponse)

    def list_flink_deployment_job_checkpoints(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkCheckpointsResponse:
        """`GET /api/v1/flink-deployments/{deployment_id}/job/checkpoints`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/job/checkpoints",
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
        return decode_response(response, FlinkCheckpointsResponse)

    def retrieve_flink_deployment_job_graph(
        self,
        deployment_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkJobGraph:
        """`GET /api/v1/flink-deployments/{deployment_id}/job/graph`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/job/graph",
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
        return decode_response(response, FlinkJobGraph)


class FlinkJobsWithRawResponse:
    """The methods of :class:`FlinkJobs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FlinkJobs) -> None:
        self.retrieve_flink_deployment_job = to_raw_response_wrapper(
            resource.retrieve_flink_deployment_job
        )
        self.list_flink_deployment_job_checkpoints = to_raw_response_wrapper(
            resource.list_flink_deployment_job_checkpoints
        )
        self.retrieve_flink_deployment_job_graph = to_raw_response_wrapper(
            resource.retrieve_flink_deployment_job_graph
        )
