# this file is @generated
"""Helm conversion runs API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    HelmConversionEngine,
    HelmConversionEngineLiteral,
    HelmConversionRunFileResponse,
    HelmConversionRunResponse,
    StartHelmConversionRunRequest,
    WorkloadEgress,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncBinaryResponse,
    BinaryResponse,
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

if t.TYPE_CHECKING:
    from ..models import (
        WorkloadEgressParam,
    )


class AsyncHelmConversionRuns(ApiBaseAsync):
    """Helm conversion runs API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncHelmConversionRunsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncHelmConversionRunsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[HelmConversionRunResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs`.

        :param limit: At most this many runs, newest first (default 50, at most 200)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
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
        return decode_response(response, list[HelmConversionRunResponse])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        chart_path: str,
        engine: HelmConversionEngine | HelmConversionEngineLiteral,
        repository_id: UUID,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        ref: str | None | Unset = UNSET,
        values_file: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HelmConversionRunResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs`.

        :param chart_path: The chart's directory, repository-relative; `.` is the root.
        :param ref: What is converted, never what is pushed. Absent: the repository's default ref.
        :param values_file: A values file, relative to the repository root."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    StartHelmConversionRunRequest(
                        chart_path=chart_path,
                        egress=egress,
                        engine=engine,
                        ref=ref,
                        repository_id=repository_id,
                        values_file=values_file,
                    ),
                    StartHelmConversionRunRequest,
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
        return decode_response(response, HelmConversionRunResponse)

    async def retrieve(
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
    ) -> HelmConversionRunResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}",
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
        return decode_response(response, HelmConversionRunResponse)

    async def cancel(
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
    ) -> HelmConversionRunResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/cancel`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/cancel",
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
        return decode_response(response, HelmConversionRunResponse)

    async def download(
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
    ) -> AsyncBinaryResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/download`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/download",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                binary=True,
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
        return AsyncBinaryResponse(response)

    async def list_files(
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
    ) -> builtins.list[HelmConversionRunFileResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/files`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/files",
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
        return decode_response(response, list[HelmConversionRunFileResponse])


class AsyncHelmConversionRunsWithRawResponse:
    """The methods of :class:`AsyncHelmConversionRuns`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncHelmConversionRuns) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.cancel = async_to_raw_response_wrapper(resource.cancel)
        self.download = async_to_raw_response_wrapper(resource.download)
        self.list_files = async_to_raw_response_wrapper(resource.list_files)


class HelmConversionRuns(ApiBaseSync):
    """Helm conversion runs API."""

    @property
    def with_raw_response(self) -> HelmConversionRunsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return HelmConversionRunsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[HelmConversionRunResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs`.

        :param limit: At most this many runs, newest first (default 50, at most 200)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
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
        return decode_response(response, list[HelmConversionRunResponse])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        chart_path: str,
        engine: HelmConversionEngine | HelmConversionEngineLiteral,
        repository_id: UUID,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        ref: str | None | Unset = UNSET,
        values_file: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HelmConversionRunResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs`.

        :param chart_path: The chart's directory, repository-relative; `.` is the root.
        :param ref: What is converted, never what is pushed. Absent: the repository's default ref.
        :param values_file: A values file, relative to the repository root."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    StartHelmConversionRunRequest(
                        chart_path=chart_path,
                        egress=egress,
                        engine=engine,
                        ref=ref,
                        repository_id=repository_id,
                        values_file=values_file,
                    ),
                    StartHelmConversionRunRequest,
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
        return decode_response(response, HelmConversionRunResponse)

    def retrieve(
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
    ) -> HelmConversionRunResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}",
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
        return decode_response(response, HelmConversionRunResponse)

    def cancel(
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
    ) -> HelmConversionRunResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/cancel`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/cancel",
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
        return decode_response(response, HelmConversionRunResponse)

    def download(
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
    ) -> BinaryResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/download`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/download",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                binary=True,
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
        return BinaryResponse(response)

    def list_files(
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
    ) -> builtins.list[HelmConversionRunFileResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/files`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/files",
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
        return decode_response(response, list[HelmConversionRunFileResponse])


class HelmConversionRunsWithRawResponse:
    """The methods of :class:`HelmConversionRuns`, returning an :class:`APIResponse`."""

    def __init__(self, resource: HelmConversionRuns) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.cancel = to_raw_response_wrapper(resource.cancel)
        self.download = to_raw_response_wrapper(resource.download)
        self.list_files = to_raw_response_wrapper(resource.list_files)
