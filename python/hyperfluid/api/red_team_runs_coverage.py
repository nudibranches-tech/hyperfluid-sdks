# this file is @generated
"""Red team runs coverage API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    RedTeamCoverageSummaryResponse,
    RedTeamCoverageUnitResponse,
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


class AsyncRedTeamRunsCoverage(ApiBaseAsync):
    """Red team runs coverage API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRedTeamRunsCoverageWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRedTeamRunsCoverageWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamCoverageUnitResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[RedTeamCoverageUnitResponse])

    async def retrieve_summary(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamCoverageSummaryResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage/summary`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage/summary",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, RedTeamCoverageSummaryResponse)


class AsyncRedTeamRunsCoverageWithRawResponse:
    """The methods of :class:`AsyncRedTeamRunsCoverage`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRedTeamRunsCoverage) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve_summary = async_to_raw_response_wrapper(resource.retrieve_summary)


class RedTeamRunsCoverage(ApiBaseSync):
    """Red team runs coverage API."""

    @property
    def with_raw_response(self) -> RedTeamRunsCoverageWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RedTeamRunsCoverageWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamCoverageUnitResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[RedTeamCoverageUnitResponse])

    def retrieve_summary(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamCoverageSummaryResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage/summary`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage/summary",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, RedTeamCoverageSummaryResponse)


class RedTeamRunsCoverageWithRawResponse:
    """The methods of :class:`RedTeamRunsCoverage`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RedTeamRunsCoverage) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve_summary = to_raw_response_wrapper(resource.retrieve_summary)
