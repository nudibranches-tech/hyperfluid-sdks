# this file is @generated
"""Pipelines stats API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    PipelinesStats,
    PipelineStats,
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
    serialize_query_params,
)


class AsyncPipelinesStatsApi(ApiBaseAsync):
    """Pipelines stats API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncPipelinesStatsApiWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncPipelinesStatsApiWithRawResponse(self)

    async def get_pipelines_stats(
        self,
        organization_id: UUID,
        *,
        harbor_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelinesStats:
        """`GET /api/v1/organizations/{organization_id}/pipelines/stats`.

        :param harbor_id: Restrict the counts and `recent` rows to one harbor of this organization (exact match). Absent covers the whole org. Authorized as the list route is: against this harbor when given, against the whole organization when not."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/stats",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "harbor_id": harbor_id,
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
        return decode_response(response, PipelinesStats)

    async def get_pipeline_stats(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelineStats:
        """`GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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
        return decode_response(response, PipelineStats)


class AsyncPipelinesStatsApiWithRawResponse:
    """The methods of :class:`AsyncPipelinesStatsApi`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncPipelinesStatsApi) -> None:
        self.get_pipelines_stats = async_to_raw_response_wrapper(
            resource.get_pipelines_stats
        )
        self.get_pipeline_stats = async_to_raw_response_wrapper(
            resource.get_pipeline_stats
        )


class PipelinesStatsApi(ApiBaseSync):
    """Pipelines stats API."""

    @property
    def with_raw_response(self) -> PipelinesStatsApiWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return PipelinesStatsApiWithRawResponse(self)

    def get_pipelines_stats(
        self,
        organization_id: UUID,
        *,
        harbor_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelinesStats:
        """`GET /api/v1/organizations/{organization_id}/pipelines/stats`.

        :param harbor_id: Restrict the counts and `recent` rows to one harbor of this organization (exact match). Absent covers the whole org. Authorized as the list route is: against this harbor when given, against the whole organization when not."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/stats",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "harbor_id": harbor_id,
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
        return decode_response(response, PipelinesStats)

    def get_pipeline_stats(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelineStats:
        """`GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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
        return decode_response(response, PipelineStats)


class PipelinesStatsApiWithRawResponse:
    """The methods of :class:`PipelinesStatsApi`, returning an :class:`APIResponse`."""

    def __init__(self, resource: PipelinesStatsApi) -> None:
        self.get_pipelines_stats = to_raw_response_wrapper(resource.get_pipelines_stats)
        self.get_pipeline_stats = to_raw_response_wrapper(resource.get_pipeline_stats)
