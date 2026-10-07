# this file is @generated
"""Buckets API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AbortMultipartUploadRequest,
    ArchiveDownloadResponse,
    ArchiveExportRequest,
    ArchiveImportRequest,
    BucketArchiveOperation,
    BucketCredentials,
    BucketObjectListing,
    CompletedPartInfo,
    CompleteMultipartUploadRequest,
    CreateHfBucketRequest,
    DedupingStrategy,
    HfBucketDetail,
    HfBucketView,
    PatchHfBucketRequest,
    PrepareArchiveImportRequest,
    PrepareArchiveImportResponse,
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


class AsyncBuckets(ApiBaseAsync):
    """Buckets API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncBucketsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncBucketsWithRawResponse(self)

    async def list(
        self,
        harbor_id: UUID,
        *,
        name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[HfBucketView]:
        """`GET /api/v1/harbors/{harbor_id}/buckets`.

        :param name: Filter by exact bucket name (unique within a harbor)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "name": name,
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
        return decode_response(response, list[HfBucketView])

    async def create(
        self,
        harbor_id: UUID,
        *,
        name: str,
        zone_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfBucketView:
        """`POST /api/v1/harbors/{harbor_id}/buckets`.

        :param zone_id: Storage zone the bucket lands in; omit for the primary. A non-default value must be a zone the org has enabled."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateHfBucketRequest(
                        name=name,
                        zone_id=zone_id,
                    ),
                    CreateHfBucketRequest,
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
        return decode_response(response, HfBucketView)

    async def retrieve(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfBucketDetail:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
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
        return decode_response(response, HfBucketDetail)

    async def delete(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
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

    async def update(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        freeze_writes: bool | None | Unset = UNSET,
        quota_gb: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfBucketView:
        """`PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`.

        :param freeze_writes: Toggle write freeze. Reads stay unaffected.
        :param quota_gb: New per-bucket quota in GB. `Some(0)` clears the quota (admins only)."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    PatchHfBucketRequest(
                        freeze_writes=freeze_writes,
                        quota_gb=quota_gb,
                    ),
                    PatchHfBucketRequest,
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
        return decode_response(response, HfBucketView)

    async def archive_export(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        destination_bucket_name: str,
        destination_file_name: str,
        destination_file_path: str | None | Unset = UNSET,
        prefix: str | None | Unset = UNSET,
        strip_prefix: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketArchiveOperation:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export`.

        :param destination_bucket_name: Staging bucket the exported archive is written to (same Harbor).
        :param prefix: Prefix filtering which objects are included in the archive.
        :param strip_prefix: Whether to strip the prefix from paths inside the archive."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    ArchiveExportRequest(
                        destination_bucket_name=destination_bucket_name,
                        destination_file_name=destination_file_name,
                        destination_file_path=destination_file_path,
                        prefix=prefix,
                        strip_prefix=strip_prefix,
                    ),
                    ArchiveExportRequest,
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
        return decode_response(response, BucketArchiveOperation)

    async def archive_import(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        destination_bucket_name: str,
        file_path: str,
        deduping_strategy: DedupingStrategy | None | Unset = UNSET,
        prefix: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketArchiveOperation:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import`.

        :param destination_bucket_name: Staging bucket the archive was uploaded to (from prepare).
        :param file_path: Full path to the uploaded archive (from the prepare response).
        :param prefix: Optional prefix files are extracted under in the target bucket."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    ArchiveImportRequest(
                        deduping_strategy=deduping_strategy,
                        destination_bucket_name=destination_bucket_name,
                        file_path=file_path,
                        prefix=prefix,
                    ),
                    ArchiveImportRequest,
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
        return decode_response(response, BucketArchiveOperation)

    async def archive_import_abort_multipart(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        bucket: str,
        key: str,
        upload_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    AbortMultipartUploadRequest(
                        bucket=bucket,
                        key=key,
                        upload_id=upload_id,
                    ),
                    AbortMultipartUploadRequest,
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

    async def archive_import_complete_multipart(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        bucket: str,
        key: str,
        parts: builtins.list[CompletedPartInfo],
        upload_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart`.

        :param bucket: Staging bucket (same Harbor) holding the parts."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    CompleteMultipartUploadRequest(
                        bucket=bucket,
                        key=key,
                        parts=parts,
                        upload_id=upload_id,
                    ),
                    CompleteMultipartUploadRequest,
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

    async def archive_import_prepare(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        destination_bucket_name: str,
        destination_file_name: str,
        file_size: int,
        destination_file_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PrepareArchiveImportResponse:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare`.

        :param destination_bucket_name: Staging bucket the archive object is uploaded to (same Harbor).
        :param destination_file_name: The name of the archive file.
        :param destination_file_path: Optional path prefix within the staging bucket.
        :param file_size: The size of the file in bytes — determines the upload strategy."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    PrepareArchiveImportRequest(
                        destination_bucket_name=destination_bucket_name,
                        destination_file_name=destination_file_name,
                        destination_file_path=destination_file_path,
                        file_size=file_size,
                    ),
                    PrepareArchiveImportRequest,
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
        decoded: PrepareArchiveImportResponse = decode_response(
            response, PrepareArchiveImportResponse
        )
        return decoded

    async def archive_operations(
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

    async def retrieve_archive_operation(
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

    async def download_archive_operation(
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

        :param expires_in: URL expiration in seconds (default 3600, max 86400)."""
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

    async def list_credentials(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketCredentials:
        """Returns the harbor RGW **tenant-owner** access/secret key
        (`s3:*` on every bucket in the tenant, not just this one). Requires
        `bucket:credentials_read` (Owner tier) — deliberately stricter than
        `bucket:read`, which only gates metadata."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/credentials",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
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
        return decode_response(response, BucketCredentials)

    async def list_objects(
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

    async def delete_objects(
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

    async def download_object(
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
    ) -> bytes:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download`."""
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
        return response.content

    async def upload_object(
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


class AsyncBucketsWithRawResponse:
    """The methods of :class:`AsyncBuckets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncBuckets) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.archive_export = async_to_raw_response_wrapper(resource.archive_export)
        self.archive_import = async_to_raw_response_wrapper(resource.archive_import)
        self.archive_import_abort_multipart = async_to_raw_response_wrapper(
            resource.archive_import_abort_multipart
        )
        self.archive_import_complete_multipart = async_to_raw_response_wrapper(
            resource.archive_import_complete_multipart
        )
        self.archive_import_prepare = async_to_raw_response_wrapper(
            resource.archive_import_prepare
        )
        self.archive_operations = async_to_raw_response_wrapper(
            resource.archive_operations
        )
        self.retrieve_archive_operation = async_to_raw_response_wrapper(
            resource.retrieve_archive_operation
        )
        self.download_archive_operation = async_to_raw_response_wrapper(
            resource.download_archive_operation
        )
        self.list_credentials = async_to_raw_response_wrapper(resource.list_credentials)
        self.list_objects = async_to_raw_response_wrapper(resource.list_objects)
        self.delete_objects = async_to_raw_response_wrapper(resource.delete_objects)
        self.download_object = async_to_raw_response_wrapper(resource.download_object)
        self.upload_object = async_to_raw_response_wrapper(resource.upload_object)


class Buckets(ApiBaseSync):
    """Buckets API."""

    @property
    def with_raw_response(self) -> BucketsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return BucketsWithRawResponse(self)

    def list(
        self,
        harbor_id: UUID,
        *,
        name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[HfBucketView]:
        """`GET /api/v1/harbors/{harbor_id}/buckets`.

        :param name: Filter by exact bucket name (unique within a harbor)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "name": name,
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
        return decode_response(response, list[HfBucketView])

    def create(
        self,
        harbor_id: UUID,
        *,
        name: str,
        zone_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfBucketView:
        """`POST /api/v1/harbors/{harbor_id}/buckets`.

        :param zone_id: Storage zone the bucket lands in; omit for the primary. A non-default value must be a zone the org has enabled."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateHfBucketRequest(
                        name=name,
                        zone_id=zone_id,
                    ),
                    CreateHfBucketRequest,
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
        return decode_response(response, HfBucketView)

    def retrieve(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfBucketDetail:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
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
        return decode_response(response, HfBucketDetail)

    def delete(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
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

    def update(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        freeze_writes: bool | None | Unset = UNSET,
        quota_gb: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfBucketView:
        """`PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`.

        :param freeze_writes: Toggle write freeze. Reads stay unaffected.
        :param quota_gb: New per-bucket quota in GB. `Some(0)` clears the quota (admins only)."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    PatchHfBucketRequest(
                        freeze_writes=freeze_writes,
                        quota_gb=quota_gb,
                    ),
                    PatchHfBucketRequest,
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
        return decode_response(response, HfBucketView)

    def archive_export(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        destination_bucket_name: str,
        destination_file_name: str,
        destination_file_path: str | None | Unset = UNSET,
        prefix: str | None | Unset = UNSET,
        strip_prefix: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketArchiveOperation:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export`.

        :param destination_bucket_name: Staging bucket the exported archive is written to (same Harbor).
        :param prefix: Prefix filtering which objects are included in the archive.
        :param strip_prefix: Whether to strip the prefix from paths inside the archive."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    ArchiveExportRequest(
                        destination_bucket_name=destination_bucket_name,
                        destination_file_name=destination_file_name,
                        destination_file_path=destination_file_path,
                        prefix=prefix,
                        strip_prefix=strip_prefix,
                    ),
                    ArchiveExportRequest,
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
        return decode_response(response, BucketArchiveOperation)

    def archive_import(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        destination_bucket_name: str,
        file_path: str,
        deduping_strategy: DedupingStrategy | None | Unset = UNSET,
        prefix: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketArchiveOperation:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import`.

        :param destination_bucket_name: Staging bucket the archive was uploaded to (from prepare).
        :param file_path: Full path to the uploaded archive (from the prepare response).
        :param prefix: Optional prefix files are extracted under in the target bucket."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    ArchiveImportRequest(
                        deduping_strategy=deduping_strategy,
                        destination_bucket_name=destination_bucket_name,
                        file_path=file_path,
                        prefix=prefix,
                    ),
                    ArchiveImportRequest,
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
        return decode_response(response, BucketArchiveOperation)

    def archive_import_abort_multipart(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        bucket: str,
        key: str,
        upload_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    AbortMultipartUploadRequest(
                        bucket=bucket,
                        key=key,
                        upload_id=upload_id,
                    ),
                    AbortMultipartUploadRequest,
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

    def archive_import_complete_multipart(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        bucket: str,
        key: str,
        parts: builtins.list[CompletedPartInfo],
        upload_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart`.

        :param bucket: Staging bucket (same Harbor) holding the parts."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    CompleteMultipartUploadRequest(
                        bucket=bucket,
                        key=key,
                        parts=parts,
                        upload_id=upload_id,
                    ),
                    CompleteMultipartUploadRequest,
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

    def archive_import_prepare(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        destination_bucket_name: str,
        destination_file_name: str,
        file_size: int,
        destination_file_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PrepareArchiveImportResponse:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare`.

        :param destination_bucket_name: Staging bucket the archive object is uploaded to (same Harbor).
        :param destination_file_name: The name of the archive file.
        :param destination_file_path: Optional path prefix within the staging bucket.
        :param file_size: The size of the file in bytes — determines the upload strategy."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    PrepareArchiveImportRequest(
                        destination_bucket_name=destination_bucket_name,
                        destination_file_name=destination_file_name,
                        destination_file_path=destination_file_path,
                        file_size=file_size,
                    ),
                    PrepareArchiveImportRequest,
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
        decoded: PrepareArchiveImportResponse = decode_response(
            response, PrepareArchiveImportResponse
        )
        return decoded

    def archive_operations(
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

    def retrieve_archive_operation(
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

    def download_archive_operation(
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

        :param expires_in: URL expiration in seconds (default 3600, max 86400)."""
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

    def list_credentials(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketCredentials:
        """Returns the harbor RGW **tenant-owner** access/secret key
        (`s3:*` on every bucket in the tenant, not just this one). Requires
        `bucket:credentials_read` (Owner tier) — deliberately stricter than
        `bucket:read`, which only gates metadata."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/credentials",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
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
        return decode_response(response, BucketCredentials)

    def list_objects(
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

    def delete_objects(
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

    def download_object(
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
    ) -> bytes:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/objects/download`."""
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
        return response.content

    def upload_object(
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


class BucketsWithRawResponse:
    """The methods of :class:`Buckets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Buckets) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.archive_export = to_raw_response_wrapper(resource.archive_export)
        self.archive_import = to_raw_response_wrapper(resource.archive_import)
        self.archive_import_abort_multipart = to_raw_response_wrapper(
            resource.archive_import_abort_multipart
        )
        self.archive_import_complete_multipart = to_raw_response_wrapper(
            resource.archive_import_complete_multipart
        )
        self.archive_import_prepare = to_raw_response_wrapper(
            resource.archive_import_prepare
        )
        self.archive_operations = to_raw_response_wrapper(resource.archive_operations)
        self.retrieve_archive_operation = to_raw_response_wrapper(
            resource.retrieve_archive_operation
        )
        self.download_archive_operation = to_raw_response_wrapper(
            resource.download_archive_operation
        )
        self.list_credentials = to_raw_response_wrapper(resource.list_credentials)
        self.list_objects = to_raw_response_wrapper(resource.list_objects)
        self.delete_objects = to_raw_response_wrapper(resource.delete_objects)
        self.download_object = to_raw_response_wrapper(resource.download_object)
        self.upload_object = to_raw_response_wrapper(resource.upload_object)
