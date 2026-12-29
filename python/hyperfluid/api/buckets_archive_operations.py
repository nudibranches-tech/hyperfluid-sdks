# this file is @generated
"""Buckets archive operations API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ArchiveDownloadResponse,
    BucketArchiveOperation,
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


class AsyncBucketsArchiveOperations(ApiBaseAsync):
    """Buckets archive operations API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncBucketsArchiveOperationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncBucketsArchiveOperationsWithRawResponse(self)

    async def list(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[BucketArchiveOperation]:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "limit": limit,
                        "offset": offset,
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
        return decode_response(response, list[BucketArchiveOperation])

    async def retrieve(
        self,
        harbor_id: UUID,
        bucket_name: str,
        operation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketArchiveOperation:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                    "operation_id": encode_path_param(
                        "operation_id", operation_id, "simple", False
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
        return decode_response(response, BucketArchiveOperation)

    async def download(
        self,
        harbor_id: UUID,
        bucket_name: str,
        operation_id: UUID,
        *,
        expires_in: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArchiveDownloadResponse:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download`.

        :param expires_in: URL expiration in seconds. An explicit staging bucket: default 3600, max 86400. Transit: default 300, max 3600 and never past the export's expiry."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                    "operation_id": encode_path_param(
                        "operation_id", operation_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "expires_in": expires_in,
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
        return decode_response(response, ArchiveDownloadResponse)


class AsyncBucketsArchiveOperationsWithRawResponse:
    """The methods of :class:`AsyncBucketsArchiveOperations`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncBucketsArchiveOperations) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.download = async_to_raw_response_wrapper(resource.download)


class BucketsArchiveOperations(ApiBaseSync):
    """Buckets archive operations API."""

    @property
    def with_raw_response(self) -> BucketsArchiveOperationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return BucketsArchiveOperationsWithRawResponse(self)

    def list(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[BucketArchiveOperation]:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "limit": limit,
                        "offset": offset,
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
        return decode_response(response, list[BucketArchiveOperation])

    def retrieve(
        self,
        harbor_id: UUID,
        bucket_name: str,
        operation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketArchiveOperation:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                    "operation_id": encode_path_param(
                        "operation_id", operation_id, "simple", False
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
        return decode_response(response, BucketArchiveOperation)

    def download(
        self,
        harbor_id: UUID,
        bucket_name: str,
        operation_id: UUID,
        *,
        expires_in: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArchiveDownloadResponse:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download`.

        :param expires_in: URL expiration in seconds. An explicit staging bucket: default 3600, max 86400. Transit: default 300, max 3600 and never past the export's expiry."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-operations/{operation_id}/download",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                    "operation_id": encode_path_param(
                        "operation_id", operation_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "expires_in": expires_in,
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
        return decode_response(response, ArchiveDownloadResponse)


class BucketsArchiveOperationsWithRawResponse:
    """The methods of :class:`BucketsArchiveOperations`, returning an :class:`APIResponse`."""

    def __init__(self, resource: BucketsArchiveOperations) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.download = to_raw_response_wrapper(resource.download)
