# this file is @generated
"""Buckets objects versions API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BucketObjectVersionListing,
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


class AsyncBucketsObjectsVersions(ApiBaseAsync):
    """Buckets objects versions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncBucketsObjectsVersionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncBucketsObjectsVersionsWithRawResponse(self)

    async def list(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        prefix: str | None = None,
        delimiter: str | None = None,
        key_marker: str | None = None,
        version_id_marker: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketObjectVersionListing:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions",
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
                        "key_marker": key_marker,
                        "version_id_marker": version_id_marker,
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
        return decode_response(response, BucketObjectVersionListing)

    async def delete(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        key: str,
        version_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Deletes one version for good, or removes a delete marker (which makes the
        version under it current again). Nothing brings a deleted version back."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions",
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

    async def restore(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        key: str,
        version_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Makes an old version the current one again by copying it onto its key: the
        history keeps every version, the restored one included. Objects over 5 GiB
        cannot be restored this way (the single-request copy limit)."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions/restore",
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


class AsyncBucketsObjectsVersionsWithRawResponse:
    """The methods of :class:`AsyncBucketsObjectsVersions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncBucketsObjectsVersions) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.restore = async_to_raw_response_wrapper(resource.restore)


class BucketsObjectsVersions(ApiBaseSync):
    """Buckets objects versions API."""

    @property
    def with_raw_response(self) -> BucketsObjectsVersionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return BucketsObjectsVersionsWithRawResponse(self)

    def list(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        prefix: str | None = None,
        delimiter: str | None = None,
        key_marker: str | None = None,
        version_id_marker: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketObjectVersionListing:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions",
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
                        "key_marker": key_marker,
                        "version_id_marker": version_id_marker,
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
        return decode_response(response, BucketObjectVersionListing)

    def delete(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        key: str,
        version_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Deletes one version for good, or removes a delete marker (which makes the
        version under it current again). Nothing brings a deleted version back."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions",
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

    def restore(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        key: str,
        version_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Makes an old version the current one again by copying it onto its key: the
        history keeps every version, the restored one included. Objects over 5 GiB
        cannot be restored this way (the single-request copy limit)."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/versions/restore",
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


class BucketsObjectsVersionsWithRawResponse:
    """The methods of :class:`BucketsObjectsVersions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: BucketsObjectsVersions) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.restore = to_raw_response_wrapper(resource.restore)
