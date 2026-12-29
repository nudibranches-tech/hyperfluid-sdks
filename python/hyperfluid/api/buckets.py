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
    ArchivePartUrls,
    ArchiveSelection,
    ArchiveTransitInfo,
    BucketArchiveOperation,
    BucketCredentials,
    BucketLifecycleResponse,
    BucketObjectLockResponse,
    BucketTagInput,
    BucketVersioningRequestStatus,
    BucketVersioningRequestStatusLiteral,
    BucketVersioningResponse,
    CompletedPartInfo,
    CompleteMultipartUploadRequest,
    CreateHfBucketRequest,
    DedupingStrategy,
    DefaultRetentionInput,
    HfBucketDetail,
    HfBucketView,
    LifecycleRuleInput,
    ObjectLockInput,
    PatchHfBucketRequest,
    PrepareArchiveImportRequest,
    PrepareArchiveImportResponse,
    SetBucketLifecycleRequest,
    SetBucketObjectLockRequest,
    SetBucketVersioningRequest,
    SignArchivePartUrlsRequest,
    TransferConflict,
    TransferConflictLiteral,
    TransferObjectsRequest,
    TransferOperation,
    TransferOperationLiteral,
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
from .buckets_tags import (
    AsyncBucketsTags,
    AsyncBucketsTagsWithRawResponse,
    BucketsTags,
    BucketsTagsWithRawResponse,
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
        ArchiveSelectionParam,
        BucketTagInputParam,
        CompletedPartInfoParam,
        DedupingStrategyParam,
        DefaultRetentionInputParam,
        LifecycleRuleInputParam,
        ObjectLockInputParam,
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

    @functools.cached_property
    def tags(self) -> AsyncBucketsTags:
        """The tags API."""
        return AsyncBucketsTags(self._cfg, self._httpx_client)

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
        lifecycle: t.Sequence[LifecycleRuleInput | LifecycleRuleInputParam]
        | None
        | Unset = UNSET,
        object_lock: ObjectLockInput | ObjectLockInputParam | None | Unset = UNSET,
        quota_gb: int | None | Unset = UNSET,
        sensitivity: str | None | Unset = UNSET,
        tags: t.Sequence[BucketTagInput | BucketTagInputParam] | None | Unset = UNSET,
        versioning: bool | None | Unset = UNSET,
        zone_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfBucketView:
        """`POST /api/v1/harbors/{harbor_id}/buckets`.

        :param lifecycle: Lifecycle rules. Omitted or empty writes nothing. Needs `bucket:update`, plus `bucket:protection_update` for a rule that deletes previous versions or expires anything on a locked bucket.
        :param name: On an `s3`-driver zone this is the suffix only: the console prepends the organization's prefix before anything is created.
        :param quota_gb: Per-bucket quota in GB, at least 1. Omit it to take the organization's default per-bucket quota on the zone. A quota above the ceiling of the organization's grant on the zone's backend is refused (403), never lowered.
        :param sensitivity: Data classification. `High` is refused when the zone's resolved backend perimeter is `Outside` the customer's certified perimeter. Absent means "unset / low default".
        :param tags: Bucket tags. Omitted or empty writes nothing. Needs `bucket:update`.
        :param versioning: `true` turns object versioning on from the first write; omitted or `false` writes nothing. Needs `bucket:protection_update` on the bucket. Versioning cannot be removed later, only suspended.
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
                        lifecycle=lifecycle,
                        name=name,
                        object_lock=object_lock,
                        quota_gb=quota_gb,
                        sensitivity=sensitivity,
                        tags=tags,
                        versioning=versioning,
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
        delete_contents: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`.

        :param delete_contents: Also delete everything the bucket holds: every object, previous version, delete marker and unfinished upload. Without it, the bucket is deleted only when it is empty. A bucket under Object Lock is never emptied, whatever this says."""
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
                query_params=serialize_query_params(
                    {
                        "delete_contents": delete_contents,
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
        :param quota_gb: New per-bucket quota in GB. `0` clears the quota (admins only).
        :param sensitivity: Raise or lower the data classification. Raising to `High` is refused when the bucket's zone resolves to a backend whose perimeter is `Outside` the customer's certified perimeter."""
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
        destination_bucket_name: str | None | Unset = UNSET,
        destination_file_name: str | None | Unset = UNSET,
        destination_file_path: str | None | Unset = UNSET,
        prefix: str | None | Unset = UNSET,
        selection: ArchiveSelection | ArchiveSelectionParam | None | Unset = UNSET,
        strip_prefix: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketArchiveOperation:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export`.

        :param destination_bucket_name: Staging bucket the exported archive is written to (same Harbor). Absent: the environment's transit space.
        :param destination_file_name: Defaults to `<bucket_name>.zip`.
        :param destination_file_path: Path within an explicit staging bucket. Refused with transit.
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
                        selection=selection,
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
        file_path: str,
        deduping_strategy: DedupingStrategy
        | DedupingStrategyParam
        | None
        | Unset = UNSET,
        destination_bucket_name: str | None | Unset = UNSET,
        prefix: str | None | Unset = UNSET,
        upload_operation_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketArchiveOperation:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import`.

        :param destination_bucket_name: Staging bucket the archive was uploaded to (from prepare); absent for a transit upload.
        :param file_path: Full path to the uploaded archive (from the prepare response).
        :param prefix: Optional prefix files are extracted under in the target bucket.
        :param upload_operation_id: The transit upload reservation prepare returned; required for transit."""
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
                        upload_operation_id=upload_operation_id,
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
        key: str,
        upload_id: str,
        bucket: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart`.

        :param bucket: Staging bucket (same Harbor) holding the parts; absent for transit."""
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
        key: str,
        parts: t.Sequence[CompletedPartInfo | CompletedPartInfoParam],
        upload_id: str,
        bucket: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart`.

        :param bucket: Staging bucket (same Harbor) holding the parts; absent for transit."""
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

    async def archive_import_part_urls(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        part_numbers: builtins.list[int],
        upload_id: str,
        upload_operation_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArchivePartUrls:
        """Sign parts of a transit upload again. A part URL lives 15
        minutes, so an upload that lasts longer asks for the next ones as it goes:
        the caller is authorized anew each time, on their own open reservation, and
        every URL still signs the length the size declared at prepare gives it.

        :param part_numbers: At most 100, each one a part prepare named.
        :param upload_id: The multipart upload prepare started.
        :param upload_operation_id: The reservation prepare returned."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/part-urls",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    SignArchivePartUrlsRequest(
                        part_numbers=part_numbers,
                        upload_id=upload_id,
                        upload_operation_id=upload_operation_id,
                    ),
                    SignArchivePartUrlsRequest,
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
        return decode_response(response, ArchivePartUrls)

    async def archive_import_prepare(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        destination_file_name: str,
        file_size: int,
        destination_bucket_name: str | None | Unset = UNSET,
        destination_file_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PrepareArchiveImportResponse:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare`.

        :param destination_bucket_name: Staging bucket the archive object is uploaded to (same Harbor). Absent: the environment's transit space.
        :param destination_file_name: The name of the archive file.
        :param destination_file_path: Optional path prefix within the staging bucket. Refused with transit.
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

    async def delete_archive_import_upload(
        self,
        harbor_id: UUID,
        bucket_name: str,
        upload_operation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Release a transit upload reservation whose upload or import failed, by the
        `upload_operation_id` prepare returned: the creator's slot is free at once
        rather than two hours later, and what was uploaded is removed."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/uploads/{upload_operation_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                    "upload_operation_id": encode_path_param(
                        "upload_operation_id", upload_operation_id, "simple", False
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

    async def archive_transit(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArchiveTransitInfo:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-transit`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-transit",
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
        return decode_response(response, ArchiveTransitInfo)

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
        """Returns an S3 key that reads and writes this one bucket. Requires
        `bucket:credentials_read` (Owner tier), not only `bucket:read`.

        Idempotent: a repeat call returns the same credential until it is rotated or
        revoked."""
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

    async def retrieve_lifecycle(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketLifecycleResponse:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle",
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
        return decode_response(response, BucketLifecycleResponse)

    async def update_lifecycle(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        rules: t.Sequence[LifecycleRuleInput | LifecycleRuleInputParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketLifecycleResponse:
        """Replaces the bucket's lifecycle rules. A rule that deletes previous
        versions, or expires anything on a locked bucket, also needs
        `bucket:protection_update`. The answer comes once the backend holds the
        rules.

        :param rules: The whole new set of rules (S3 semantics: it replaces the old one)."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    SetBucketLifecycleRequest(
                        rules=rules,
                    ),
                    SetBucketLifecycleRequest,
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
        return decode_response(response, BucketLifecycleResponse)

    async def delete_lifecycle(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketLifecycleResponse:
        """Removes every lifecycle rule of the bucket. Allowed while the
        organization's storage is frozen: removing a rule only keeps data. With
        the zone's lifecycle unavailable or the rules refused, the setting is
        removed altogether, so the bucket's other changes stop waiting on it."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle",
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
        return decode_response(response, BucketLifecycleResponse)

    async def retrieve_object_lock(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketObjectLockResponse:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock",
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
        return decode_response(response, BucketObjectLockResponse)

    async def update_object_lock(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        default_retention: DefaultRetentionInput
        | DefaultRetentionInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketObjectLockResponse:
        """Sets or clears the default retention of a locked bucket. The lock itself
        cannot be removed: there is no DELETE."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    SetBucketObjectLockRequest(
                        default_retention=default_retention,
                    ),
                    SetBucketObjectLockRequest,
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
        return decode_response(response, BucketObjectLockResponse)

    async def create_object_transfer(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        destination_bucket_name: str,
        operation: TransferOperation | TransferOperationLiteral,
        selection: ArchiveSelection | ArchiveSelectionParam,
        destination_prefix: str | None = None,
        on_conflict: TransferConflict | TransferConflictLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketArchiveOperation:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-transfers`.

        :param destination_bucket_name: A bucket of the same environment and storage zone; may be the same bucket.
        :param destination_prefix: The folder the objects are written under: empty (the bucket's root) or ending in `/`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-transfers",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    TransferObjectsRequest(
                        destination_bucket_name=destination_bucket_name,
                        destination_prefix=destination_prefix,
                        on_conflict=on_conflict,
                        operation=operation,
                        selection=selection,
                    ),
                    TransferObjectsRequest,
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

    async def retrieve_versioning(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketVersioningResponse:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning",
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
        return decode_response(response, BucketVersioningResponse)

    async def update_versioning(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        status: BucketVersioningRequestStatus | BucketVersioningRequestStatusLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketVersioningResponse:
        """Enables or suspends versioning, or (`unset`) removes a versioning setting
        the backend never held. The answer comes once the storage backend holds
        the new state, so the returned status is the applied one."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    SetBucketVersioningRequest(
                        status=status,
                    ),
                    SetBucketVersioningRequest,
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
        return decode_response(response, BucketVersioningResponse)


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
        self.archive_import_part_urls = async_to_raw_response_wrapper(
            resource.archive_import_part_urls
        )
        self.archive_import_prepare = async_to_raw_response_wrapper(
            resource.archive_import_prepare
        )
        self.delete_archive_import_upload = async_to_raw_response_wrapper(
            resource.delete_archive_import_upload
        )
        self.archive_transit = async_to_raw_response_wrapper(resource.archive_transit)
        self.list_credentials = async_to_raw_response_wrapper(resource.list_credentials)
        self.retrieve_lifecycle = async_to_raw_response_wrapper(
            resource.retrieve_lifecycle
        )
        self.update_lifecycle = async_to_raw_response_wrapper(resource.update_lifecycle)
        self.delete_lifecycle = async_to_raw_response_wrapper(resource.delete_lifecycle)
        self.retrieve_object_lock = async_to_raw_response_wrapper(
            resource.retrieve_object_lock
        )
        self.update_object_lock = async_to_raw_response_wrapper(
            resource.update_object_lock
        )
        self.create_object_transfer = async_to_raw_response_wrapper(
            resource.create_object_transfer
        )
        self.retrieve_versioning = async_to_raw_response_wrapper(
            resource.retrieve_versioning
        )
        self.update_versioning = async_to_raw_response_wrapper(
            resource.update_versioning
        )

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

    @property
    def tags(self) -> AsyncBucketsTagsWithRawResponse:
        """The tags API."""
        return AsyncBucketsTagsWithRawResponse(self._resource.tags)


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

    @functools.cached_property
    def tags(self) -> BucketsTags:
        """The tags API."""
        return BucketsTags(self._cfg, self._httpx_client)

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
        lifecycle: t.Sequence[LifecycleRuleInput | LifecycleRuleInputParam]
        | None
        | Unset = UNSET,
        object_lock: ObjectLockInput | ObjectLockInputParam | None | Unset = UNSET,
        quota_gb: int | None | Unset = UNSET,
        sensitivity: str | None | Unset = UNSET,
        tags: t.Sequence[BucketTagInput | BucketTagInputParam] | None | Unset = UNSET,
        versioning: bool | None | Unset = UNSET,
        zone_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfBucketView:
        """`POST /api/v1/harbors/{harbor_id}/buckets`.

        :param lifecycle: Lifecycle rules. Omitted or empty writes nothing. Needs `bucket:update`, plus `bucket:protection_update` for a rule that deletes previous versions or expires anything on a locked bucket.
        :param name: On an `s3`-driver zone this is the suffix only: the console prepends the organization's prefix before anything is created.
        :param quota_gb: Per-bucket quota in GB, at least 1. Omit it to take the organization's default per-bucket quota on the zone. A quota above the ceiling of the organization's grant on the zone's backend is refused (403), never lowered.
        :param sensitivity: Data classification. `High` is refused when the zone's resolved backend perimeter is `Outside` the customer's certified perimeter. Absent means "unset / low default".
        :param tags: Bucket tags. Omitted or empty writes nothing. Needs `bucket:update`.
        :param versioning: `true` turns object versioning on from the first write; omitted or `false` writes nothing. Needs `bucket:protection_update` on the bucket. Versioning cannot be removed later, only suspended.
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
                        lifecycle=lifecycle,
                        name=name,
                        object_lock=object_lock,
                        quota_gb=quota_gb,
                        sensitivity=sensitivity,
                        tags=tags,
                        versioning=versioning,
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
        delete_contents: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/harbors/{harbor_id}/buckets/{bucket_name}`.

        :param delete_contents: Also delete everything the bucket holds: every object, previous version, delete marker and unfinished upload. Without it, the bucket is deleted only when it is empty. A bucket under Object Lock is never emptied, whatever this says."""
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
                query_params=serialize_query_params(
                    {
                        "delete_contents": delete_contents,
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
        :param quota_gb: New per-bucket quota in GB. `0` clears the quota (admins only).
        :param sensitivity: Raise or lower the data classification. Raising to `High` is refused when the bucket's zone resolves to a backend whose perimeter is `Outside` the customer's certified perimeter."""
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
        destination_bucket_name: str | None | Unset = UNSET,
        destination_file_name: str | None | Unset = UNSET,
        destination_file_path: str | None | Unset = UNSET,
        prefix: str | None | Unset = UNSET,
        selection: ArchiveSelection | ArchiveSelectionParam | None | Unset = UNSET,
        strip_prefix: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketArchiveOperation:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-export`.

        :param destination_bucket_name: Staging bucket the exported archive is written to (same Harbor). Absent: the environment's transit space.
        :param destination_file_name: Defaults to `<bucket_name>.zip`.
        :param destination_file_path: Path within an explicit staging bucket. Refused with transit.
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
                        selection=selection,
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
        file_path: str,
        deduping_strategy: DedupingStrategy
        | DedupingStrategyParam
        | None
        | Unset = UNSET,
        destination_bucket_name: str | None | Unset = UNSET,
        prefix: str | None | Unset = UNSET,
        upload_operation_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketArchiveOperation:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import`.

        :param destination_bucket_name: Staging bucket the archive was uploaded to (from prepare); absent for a transit upload.
        :param file_path: Full path to the uploaded archive (from the prepare response).
        :param prefix: Optional prefix files are extracted under in the target bucket.
        :param upload_operation_id: The transit upload reservation prepare returned; required for transit."""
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
                        upload_operation_id=upload_operation_id,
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
        key: str,
        upload_id: str,
        bucket: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/abort-multipart`.

        :param bucket: Staging bucket (same Harbor) holding the parts; absent for transit."""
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
        key: str,
        parts: t.Sequence[CompletedPartInfo | CompletedPartInfoParam],
        upload_id: str,
        bucket: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/complete-multipart`.

        :param bucket: Staging bucket (same Harbor) holding the parts; absent for transit."""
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

    def archive_import_part_urls(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        part_numbers: builtins.list[int],
        upload_id: str,
        upload_operation_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArchivePartUrls:
        """Sign parts of a transit upload again. A part URL lives 15
        minutes, so an upload that lasts longer asks for the next ones as it goes:
        the caller is authorized anew each time, on their own open reservation, and
        every URL still signs the length the size declared at prepare gives it.

        :param part_numbers: At most 100, each one a part prepare named.
        :param upload_id: The multipart upload prepare started.
        :param upload_operation_id: The reservation prepare returned."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/part-urls",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    SignArchivePartUrlsRequest(
                        part_numbers=part_numbers,
                        upload_id=upload_id,
                        upload_operation_id=upload_operation_id,
                    ),
                    SignArchivePartUrlsRequest,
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
        return decode_response(response, ArchivePartUrls)

    def archive_import_prepare(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        destination_file_name: str,
        file_size: int,
        destination_bucket_name: str | None | Unset = UNSET,
        destination_file_path: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PrepareArchiveImportResponse:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/prepare`.

        :param destination_bucket_name: Staging bucket the archive object is uploaded to (same Harbor). Absent: the environment's transit space.
        :param destination_file_name: The name of the archive file.
        :param destination_file_path: Optional path prefix within the staging bucket. Refused with transit.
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

    def delete_archive_import_upload(
        self,
        harbor_id: UUID,
        bucket_name: str,
        upload_operation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Release a transit upload reservation whose upload or import failed, by the
        `upload_operation_id` prepare returned: the creator's slot is free at once
        rather than two hours later, and what was uploaded is removed."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-import/uploads/{upload_operation_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                    "upload_operation_id": encode_path_param(
                        "upload_operation_id", upload_operation_id, "simple", False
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

    def archive_transit(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ArchiveTransitInfo:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-transit`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/archive-transit",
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
        return decode_response(response, ArchiveTransitInfo)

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
        """Returns an S3 key that reads and writes this one bucket. Requires
        `bucket:credentials_read` (Owner tier), not only `bucket:read`.

        Idempotent: a repeat call returns the same credential until it is rotated or
        revoked."""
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

    def retrieve_lifecycle(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketLifecycleResponse:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle",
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
        return decode_response(response, BucketLifecycleResponse)

    def update_lifecycle(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        rules: t.Sequence[LifecycleRuleInput | LifecycleRuleInputParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketLifecycleResponse:
        """Replaces the bucket's lifecycle rules. A rule that deletes previous
        versions, or expires anything on a locked bucket, also needs
        `bucket:protection_update`. The answer comes once the backend holds the
        rules.

        :param rules: The whole new set of rules (S3 semantics: it replaces the old one)."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    SetBucketLifecycleRequest(
                        rules=rules,
                    ),
                    SetBucketLifecycleRequest,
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
        return decode_response(response, BucketLifecycleResponse)

    def delete_lifecycle(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketLifecycleResponse:
        """Removes every lifecycle rule of the bucket. Allowed while the
        organization's storage is frozen: removing a rule only keeps data. With
        the zone's lifecycle unavailable or the rules refused, the setting is
        removed altogether, so the bucket's other changes stop waiting on it."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/lifecycle",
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
        return decode_response(response, BucketLifecycleResponse)

    def retrieve_object_lock(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketObjectLockResponse:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock",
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
        return decode_response(response, BucketObjectLockResponse)

    def update_object_lock(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        default_retention: DefaultRetentionInput
        | DefaultRetentionInputParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketObjectLockResponse:
        """Sets or clears the default retention of a locked bucket. The lock itself
        cannot be removed: there is no DELETE."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-lock",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    SetBucketObjectLockRequest(
                        default_retention=default_retention,
                    ),
                    SetBucketObjectLockRequest,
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
        return decode_response(response, BucketObjectLockResponse)

    def create_object_transfer(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        destination_bucket_name: str,
        operation: TransferOperation | TransferOperationLiteral,
        selection: ArchiveSelection | ArchiveSelectionParam,
        destination_prefix: str | None = None,
        on_conflict: TransferConflict | TransferConflictLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketArchiveOperation:
        """`POST /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-transfers`.

        :param destination_bucket_name: A bucket of the same environment and storage zone; may be the same bucket.
        :param destination_prefix: The folder the objects are written under: empty (the bucket's root) or ending in `/`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/object-transfers",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    TransferObjectsRequest(
                        destination_bucket_name=destination_bucket_name,
                        destination_prefix=destination_prefix,
                        on_conflict=on_conflict,
                        operation=operation,
                        selection=selection,
                    ),
                    TransferObjectsRequest,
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

    def retrieve_versioning(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketVersioningResponse:
        """`GET /api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning",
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
        return decode_response(response, BucketVersioningResponse)

    def update_versioning(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        status: BucketVersioningRequestStatus | BucketVersioningRequestStatusLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketVersioningResponse:
        """Enables or suspends versioning, or (`unset`) removes a versioning setting
        the backend never held. The answer comes once the storage backend holds
        the new state, so the returned status is the applied one."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/versioning",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    SetBucketVersioningRequest(
                        status=status,
                    ),
                    SetBucketVersioningRequest,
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
        return decode_response(response, BucketVersioningResponse)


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
        self.archive_import_part_urls = to_raw_response_wrapper(
            resource.archive_import_part_urls
        )
        self.archive_import_prepare = to_raw_response_wrapper(
            resource.archive_import_prepare
        )
        self.delete_archive_import_upload = to_raw_response_wrapper(
            resource.delete_archive_import_upload
        )
        self.archive_transit = to_raw_response_wrapper(resource.archive_transit)
        self.list_credentials = to_raw_response_wrapper(resource.list_credentials)
        self.retrieve_lifecycle = to_raw_response_wrapper(resource.retrieve_lifecycle)
        self.update_lifecycle = to_raw_response_wrapper(resource.update_lifecycle)
        self.delete_lifecycle = to_raw_response_wrapper(resource.delete_lifecycle)
        self.retrieve_object_lock = to_raw_response_wrapper(
            resource.retrieve_object_lock
        )
        self.update_object_lock = to_raw_response_wrapper(resource.update_object_lock)
        self.create_object_transfer = to_raw_response_wrapper(
            resource.create_object_transfer
        )
        self.retrieve_versioning = to_raw_response_wrapper(resource.retrieve_versioning)
        self.update_versioning = to_raw_response_wrapper(resource.update_versioning)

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

    @property
    def tags(self) -> BucketsTagsWithRawResponse:
        """The tags API."""
        return BucketsTagsWithRawResponse(self._resource.tags)
