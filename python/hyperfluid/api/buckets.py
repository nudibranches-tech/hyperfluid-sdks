# this file is @generated
"""Buckets API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AbortMultipartUploadRequest,
    ArchiveExportRequest,
    ArchiveImportRequest,
    BucketArchiveOperation,
    BucketCredentials,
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
from .buckets_archive_operations import (
    AsyncBucketsArchiveOperations,
    AsyncBucketsArchiveOperationsWithRawResponse,
    BucketsArchiveOperations,
    BucketsArchiveOperationsWithRawResponse,
)
from .buckets_objects import (
    AsyncBucketsObjects,
    AsyncBucketsObjectsWithRawResponse,
    BucketsObjects,
    BucketsObjectsWithRawResponse,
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
        CompletedPartInfoParam,
        DedupingStrategyParam,
    )


class AsyncBuckets(ApiBaseAsync):
    """Buckets API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncBucketsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncBucketsWithRawResponse(self)

    @functools.cached_property
    def archive_operations(self) -> AsyncBucketsArchiveOperations:
        """The archive operations API."""
        return AsyncBucketsArchiveOperations(self._cfg, self._httpx_client)

    @functools.cached_property
    def objects(self) -> AsyncBucketsObjects:
        """The objects API."""
        return AsyncBucketsObjects(self._cfg, self._httpx_client)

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
        quota_gb: int | None | Unset = UNSET,
        sensitivity: str | None | Unset = UNSET,
        zone_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfBucketView:
        """`POST /api/v1/harbors/{harbor_id}/buckets`.

        :param name: On an `s3`-driver zone this is the suffix only: the console prepends the organization's prefix (ADR-0048 D6) before anything is created.
        :param quota_gb: Per-bucket quota in GB, at least 1. Omit it to take the organization's default per-bucket quota on the zone. A quota above the ceiling of the organization's grant on the zone's backend is refused (403), never lowered (ADR-0048 D4).
        :param sensitivity: Data classification (ADR-0048 D3, decision 13). `High` is refused when the zone's resolved backend perimeter is `Outside` the customer's certified perimeter. `None` means "unset / low default".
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
                        quota_gb=quota_gb,
                        sensitivity=sensitivity,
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
        sensitivity: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfBucketView:
        """`PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`.

        :param freeze_writes: Toggle write freeze. Reads stay unaffected.
        :param quota_gb: New per-bucket quota in GB. `Some(0)` clears the quota (admins only).
        :param sensitivity: Raise or lower the data classification (ADR-0048 D3, decision 13). Raising to `High` is refused when the bucket's zone resolves to a backend whose perimeter is `Outside` the customer's certified perimeter."""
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
                        sensitivity=sensitivity,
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
        deduping_strategy: DedupingStrategy
        | DedupingStrategyParam
        | None
        | Unset = UNSET,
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
        parts: t.Sequence[CompletedPartInfo | CompletedPartInfoParam],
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
        """Returns a bucket-scoped s0 gateway key: a stable, platform-provisioned
        identity (`PlatformS3Consumer::BucketCredentialsReveal`) holding the full
        data-plane verb set on this ONE bucket, in place of the harbor-wide RGW
        tenant-owner key this replaced. Requires `bucket:credentials_read` (Owner
        tier) — deliberately stricter than `bucket:read`, which only gates
        metadata.

        Idempotent, like the static secret it replaces: the identity and its key
        are ensured, not recreated, so a repeat call returns the SAME credential
        until it is rotated or revoked."""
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


class AsyncBucketsWithRawResponse:
    """The methods of :class:`AsyncBuckets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncBuckets) -> None:
        self._resource = resource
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
        self.list_credentials = async_to_raw_response_wrapper(resource.list_credentials)

    @property
    def archive_operations(self) -> AsyncBucketsArchiveOperationsWithRawResponse:
        """The archive operations API."""
        return AsyncBucketsArchiveOperationsWithRawResponse(
            self._resource.archive_operations
        )

    @property
    def objects(self) -> AsyncBucketsObjectsWithRawResponse:
        """The objects API."""
        return AsyncBucketsObjectsWithRawResponse(self._resource.objects)


class Buckets(ApiBaseSync):
    """Buckets API."""

    @property
    def with_raw_response(self) -> BucketsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return BucketsWithRawResponse(self)

    @functools.cached_property
    def archive_operations(self) -> BucketsArchiveOperations:
        """The archive operations API."""
        return BucketsArchiveOperations(self._cfg, self._httpx_client)

    @functools.cached_property
    def objects(self) -> BucketsObjects:
        """The objects API."""
        return BucketsObjects(self._cfg, self._httpx_client)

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
        quota_gb: int | None | Unset = UNSET,
        sensitivity: str | None | Unset = UNSET,
        zone_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfBucketView:
        """`POST /api/v1/harbors/{harbor_id}/buckets`.

        :param name: On an `s3`-driver zone this is the suffix only: the console prepends the organization's prefix (ADR-0048 D6) before anything is created.
        :param quota_gb: Per-bucket quota in GB, at least 1. Omit it to take the organization's default per-bucket quota on the zone. A quota above the ceiling of the organization's grant on the zone's backend is refused (403), never lowered (ADR-0048 D4).
        :param sensitivity: Data classification (ADR-0048 D3, decision 13). `High` is refused when the zone's resolved backend perimeter is `Outside` the customer's certified perimeter. `None` means "unset / low default".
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
                        quota_gb=quota_gb,
                        sensitivity=sensitivity,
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
        sensitivity: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfBucketView:
        """`PATCH /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`.

        :param freeze_writes: Toggle write freeze. Reads stay unaffected.
        :param quota_gb: New per-bucket quota in GB. `Some(0)` clears the quota (admins only).
        :param sensitivity: Raise or lower the data classification (ADR-0048 D3, decision 13). Raising to `High` is refused when the bucket's zone resolves to a backend whose perimeter is `Outside` the customer's certified perimeter."""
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
                        sensitivity=sensitivity,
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
        deduping_strategy: DedupingStrategy
        | DedupingStrategyParam
        | None
        | Unset = UNSET,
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
        parts: t.Sequence[CompletedPartInfo | CompletedPartInfoParam],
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
        """Returns a bucket-scoped s0 gateway key: a stable, platform-provisioned
        identity (`PlatformS3Consumer::BucketCredentialsReveal`) holding the full
        data-plane verb set on this ONE bucket, in place of the harbor-wide RGW
        tenant-owner key this replaced. Requires `bucket:credentials_read` (Owner
        tier) — deliberately stricter than `bucket:read`, which only gates
        metadata.

        Idempotent, like the static secret it replaces: the identity and its key
        are ensured, not recreated, so a repeat call returns the SAME credential
        until it is rotated or revoked."""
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


class BucketsWithRawResponse:
    """The methods of :class:`Buckets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Buckets) -> None:
        self._resource = resource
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
        self.list_credentials = to_raw_response_wrapper(resource.list_credentials)

    @property
    def archive_operations(self) -> BucketsArchiveOperationsWithRawResponse:
        """The archive operations API."""
        return BucketsArchiveOperationsWithRawResponse(
            self._resource.archive_operations
        )

    @property
    def objects(self) -> BucketsObjectsWithRawResponse:
        """The objects API."""
        return BucketsObjectsWithRawResponse(self._resource.objects)
