# this file is @generated
"""Flink artifacts API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    FlinkArtifactResponse,
    FlinkArtifactsPage,
)
from ..serialization import UNSET, Unset
from ._pages import (
    AsyncFlinkArtifactsListPage,
    FlinkArtifactsListPage,
)
from ._pagination import (
    AsyncPaginator,
    PagePaging,
)
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    FileInput,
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


class AsyncFlinkArtifacts(ApiBaseAsync):
    """Flink artifacts API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFlinkArtifactsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFlinkArtifactsWithRawResponse(self)

    async def delete(
        self,
        artifact_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/flink-artifacts/{artifact_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/flink-artifacts/{artifact_id}",
                path_params={
                    "artifact_id": encode_path_param(
                        "artifact_id", artifact_id, "simple", False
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
    ) -> AsyncPaginator[FlinkArtifactResponse, AsyncFlinkArtifactsListPage]:
        """`GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts`: the first page, iterate it for every item."""

        async def fetch(page_param: int | None) -> FlinkArtifactsPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts",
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
            return decode_response(response, FlinkArtifactsPage)

        paging = PagePaging[FlinkArtifactsPage, FlinkArtifactResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncFlinkArtifactsListPage._first(fetch, page, paging)
        )

    async def upload(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        file: FileInput,
        name: str,
        version: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkArtifactResponse:
        """`POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts`.

        :param file: The jar: at most 256 MiB, a zip with `META-INF/MANIFEST.MF`.
        :param name: Lowercase letters, digits, `.`, `_` and `-`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                multipart=[
                    ("file", file, True, None),
                    ("name", name, False, None),
                    ("version", version, False, None),
                ],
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
        return decode_response(response, FlinkArtifactResponse)


class AsyncFlinkArtifactsWithRawResponse:
    """The methods of :class:`AsyncFlinkArtifacts`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFlinkArtifacts) -> None:
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.list = async_to_raw_response_wrapper(resource.list)
        self.upload = async_to_raw_response_wrapper(resource.upload)


class FlinkArtifacts(ApiBaseSync):
    """Flink artifacts API."""

    @property
    def with_raw_response(self) -> FlinkArtifactsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FlinkArtifactsWithRawResponse(self)

    def delete(
        self,
        artifact_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/flink-artifacts/{artifact_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/flink-artifacts/{artifact_id}",
                path_params={
                    "artifact_id": encode_path_param(
                        "artifact_id", artifact_id, "simple", False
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
    ) -> FlinkArtifactsListPage:
        """`GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts`: the first page, iterate it for every item."""

        def fetch(page_param: int | None) -> FlinkArtifactsPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts",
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
            return decode_response(response, FlinkArtifactsPage)

        paging = PagePaging[FlinkArtifactsPage, FlinkArtifactResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return FlinkArtifactsListPage._first(fetch, page, paging)

    def upload(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        file: FileInput,
        name: str,
        version: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FlinkArtifactResponse:
        """`POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts`.

        :param file: The jar: at most 256 MiB, a zip with `META-INF/MANIFEST.MF`.
        :param name: Lowercase letters, digits, `.`, `_` and `-`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                multipart=[
                    ("file", file, True, None),
                    ("name", name, False, None),
                    ("version", version, False, None),
                ],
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
        return decode_response(response, FlinkArtifactResponse)


class FlinkArtifactsWithRawResponse:
    """The methods of :class:`FlinkArtifacts`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FlinkArtifacts) -> None:
        self.delete = to_raw_response_wrapper(resource.delete)
        self.list = to_raw_response_wrapper(resource.list)
        self.upload = to_raw_response_wrapper(resource.upload)
