# this file is @generated
"""Buckets objects API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BucketObjectDetails,
    BucketObjectListing,
    DeletePrefixResult,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncBinaryResponse,
    BinaryResponse,
    UploadContent,
)
from .buckets_objects_versions import (
    AsyncBucketsObjectsVersions,
    AsyncBucketsObjectsVersionsWithRawResponse,
    BucketsObjectsVersions,
    BucketsObjectsVersionsWithRawResponse,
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


class AsyncBucketsObjects(ApiBaseAsync):
    """Buckets objects API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncBucketsObjectsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncBucketsObjectsWithRawResponse(self)

    @functools.cached_property
    def versions(self) -> AsyncBucketsObjectsVersions:
        """The versions API."""
        return AsyncBucketsObjectsVersions(self._cfg, self._httpx_client)

    async def list(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        prefix: str | None = None,
        delimiter: str | None = None,
        continuation_token: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketObjectListing:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "prefix": prefix,
                        "delimiter": delimiter,
                        "continuation_token": continuation_token,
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
        return decode_response(response, BucketObjectListing)

    async def delete(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        key: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "key": key,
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

    async def list_details(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        key: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketObjectDetails:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "key": key,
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
        return decode_response(response, BucketObjectDetails)

    async def download(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        key: str,
        version_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncBinaryResponse:
        """Streams an object. A `Range` header (`bytes=0-1023`) reads only these bytes.

        :param version_id: One version of the object rather than the current one."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "key": key,
                        "version_id": version_id,
                    },
                ),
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

    async def delete_prefix(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        prefix: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DeletePrefixResult:
        """`DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix`.

        :param prefix: The folder to empty: non-empty and ending with `/`."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "prefix": prefix,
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
        return decode_response(response, DeletePrefixResult)

    async def upload(
        self,
        harbor_id: UUID,
        bucket_name: str,
        body: UploadContent,
        *,
        key: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "key": key,
                    },
                ),
                upload_body=body,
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


class AsyncBucketsObjectsWithRawResponse:
    """The methods of :class:`AsyncBucketsObjects`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncBucketsObjects) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.list_details = async_to_raw_response_wrapper(resource.list_details)
        self.download = async_to_raw_response_wrapper(resource.download)
        self.delete_prefix = async_to_raw_response_wrapper(resource.delete_prefix)
        self.upload = async_to_raw_response_wrapper(resource.upload)

    @property
    def versions(self) -> AsyncBucketsObjectsVersionsWithRawResponse:
        """The versions API."""
        return AsyncBucketsObjectsVersionsWithRawResponse(self._resource.versions)


class BucketsObjects(ApiBaseSync):
    """Buckets objects API."""

    @property
    def with_raw_response(self) -> BucketsObjectsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return BucketsObjectsWithRawResponse(self)

    @functools.cached_property
    def versions(self) -> BucketsObjectsVersions:
        """The versions API."""
        return BucketsObjectsVersions(self._cfg, self._httpx_client)

    def list(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        prefix: str | None = None,
        delimiter: str | None = None,
        continuation_token: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketObjectListing:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "prefix": prefix,
                        "delimiter": delimiter,
                        "continuation_token": continuation_token,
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
        return decode_response(response, BucketObjectListing)

    def delete(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        key: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "key": key,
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

    def list_details(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        key: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketObjectDetails:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/details",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "key": key,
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
        return decode_response(response, BucketObjectDetails)

    def download(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        key: str,
        version_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BinaryResponse:
        """Streams an object. A `Range` header (`bytes=0-1023`) reads only these bytes.

        :param version_id: One version of the object rather than the current one."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "key": key,
                        "version_id": version_id,
                    },
                ),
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

    def delete_prefix(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        prefix: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DeletePrefixResult:
        """`DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix`.

        :param prefix: The folder to empty: non-empty and ending with `/`."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/prefix",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "prefix": prefix,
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
        return decode_response(response, DeletePrefixResult)

    def upload(
        self,
        harbor_id: UUID,
        bucket_name: str,
        body: UploadContent,
        *,
        key: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/upload",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                query_params=serialize_query_params(
                    {
                        "key": key,
                    },
                ),
                upload_body=body,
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


class BucketsObjectsWithRawResponse:
    """The methods of :class:`BucketsObjects`, returning an :class:`APIResponse`."""

    def __init__(self, resource: BucketsObjects) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.list_details = to_raw_response_wrapper(resource.list_details)
        self.download = to_raw_response_wrapper(resource.download)
        self.delete_prefix = to_raw_response_wrapper(resource.delete_prefix)
        self.upload = to_raw_response_wrapper(resource.upload)

    @property
    def versions(self) -> BucketsObjectsVersionsWithRawResponse:
        """The versions API."""
        return BucketsObjectsVersionsWithRawResponse(self._resource.versions)
