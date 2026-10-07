# this file is @generated
"""S3 long lived keys API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    IssuedS3Key,
    IssuedScopedS3Key,
    IssueS3KeyRequest,
    IssueScopedS3KeyRequest,
    RevokedS3Key,
    S3KeyListEntry,
    ScopedBucketRequest,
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


class AsyncS3LongLivedKeys(ApiBaseAsync):
    """S3 long lived keys API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncS3LongLivedKeysWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncS3LongLivedKeysWithRawResponse(self)

    async def list_harbor_s3_keys(
        self,
        harbor_id: UUID,
        *,
        zone_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[S3KeyListEntry]:
        """`GET /api/v1/harbors/{harbor_id}/s3-keys`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/s3-keys",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "zone_id": zone_id,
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
        return decode_response(response, list[S3KeyListEntry])

    async def create_harbor_s3_key(
        self,
        harbor_id: UUID,
        *,
        service_account_id: UUID,
        label: str | None | Unset = UNSET,
        rotate: bool | None = None,
        zone_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IssuedS3Key:
        """`POST /api/v1/harbors/{harbor_id}/s3-keys`.

        :param rotate: Without this a re-issue returns the same credential: a derived key is a pure function of `(ring, tenant, subject, epoch)`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/s3-keys",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    IssueS3KeyRequest(
                        label=label,
                        rotate=rotate,
                        service_account_id=service_account_id,
                        zone_id=zone_id,
                    ),
                    IssueS3KeyRequest,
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
        return decode_response(response, IssuedS3Key)

    async def revoke_s3_key(
        self,
        harbor_id: UUID,
        key_id: UUID,
        *,
        zone_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RevokedS3Key:
        """`DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}`."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/s3-keys/{key_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "key_id": encode_path_param("key_id", key_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "zone_id": zone_id,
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
        return decode_response(response, RevokedS3Key)

    async def create_harbor_scoped_s3_key(
        self,
        harbor_id: UUID,
        *,
        permissions: list[str],
        scopes: list[ScopedBucketRequest],
        label: str | None | Unset = UNSET,
        zone_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IssuedScopedS3Key:
        """Issue a long-lived S3 key confined to one or more buckets (optionally to
        prefixes under each) and a chosen set of data-plane verbs shared across all
        of them.

        This is the "generate a scoped key" flow: rather than the caller bringing a
        service account, the console creates a dedicated, customer-owned one carrying
        exactly the requested grants and mints the key for it. The account is a normal
        service account — visible in IAM, deletable by the customer — so revoking the
        key is either revoking it or deleting the account. The grants are unanchored
        (not platform-owned), so the customer keeps full control of them.

        The route resolves exactly ONE gateway target (one zone, hence one Ceph
        `target.tenant`) for the whole request, so every bucket in `scopes` is
        granted under that same tenant. This is correct only because all requested
        buckets belong to that one resolved zone — the frontend must only ever offer
        same-zone buckets in the picker. See [`scoped_bucket_paths`].

        If anything after the account is created fails, the account is torn down
        best-effort so a half-provisioned identity is not left behind.

        :param permissions: The S3 verbs to grant, shared across every bucket in `scopes`, as permission keys (e.g. `bucket:read_objects`). Must be a non-empty subset of the data-plane verbs; control-plane verbs are refused.
        :param scopes: The buckets (and, per bucket, optional prefixes within it) the key is confined to. At least one is required. Every bucket here is resolved under the SAME gateway target (see `issue_scoped_s3_key`'s doc comment) -- one zone, one Ceph tenant -- so they must all live in that one zone; the frontend enforces this by only offering same-zone buckets."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/scoped-s3-keys",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    IssueScopedS3KeyRequest(
                        label=label,
                        permissions=permissions,
                        scopes=scopes,
                        zone_id=zone_id,
                    ),
                    IssueScopedS3KeyRequest,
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
        return decode_response(response, IssuedScopedS3Key)


class AsyncS3LongLivedKeysWithRawResponse:
    """The methods of :class:`AsyncS3LongLivedKeys`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncS3LongLivedKeys) -> None:
        self.list_harbor_s3_keys = async_to_raw_response_wrapper(
            resource.list_harbor_s3_keys
        )
        self.create_harbor_s3_key = async_to_raw_response_wrapper(
            resource.create_harbor_s3_key
        )
        self.revoke_s3_key = async_to_raw_response_wrapper(resource.revoke_s3_key)
        self.create_harbor_scoped_s3_key = async_to_raw_response_wrapper(
            resource.create_harbor_scoped_s3_key
        )


class S3LongLivedKeys(ApiBaseSync):
    """S3 long lived keys API."""

    @property
    def with_raw_response(self) -> S3LongLivedKeysWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return S3LongLivedKeysWithRawResponse(self)

    def list_harbor_s3_keys(
        self,
        harbor_id: UUID,
        *,
        zone_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[S3KeyListEntry]:
        """`GET /api/v1/harbors/{harbor_id}/s3-keys`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/s3-keys",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "zone_id": zone_id,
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
        return decode_response(response, list[S3KeyListEntry])

    def create_harbor_s3_key(
        self,
        harbor_id: UUID,
        *,
        service_account_id: UUID,
        label: str | None | Unset = UNSET,
        rotate: bool | None = None,
        zone_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IssuedS3Key:
        """`POST /api/v1/harbors/{harbor_id}/s3-keys`.

        :param rotate: Without this a re-issue returns the same credential: a derived key is a pure function of `(ring, tenant, subject, epoch)`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/s3-keys",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    IssueS3KeyRequest(
                        label=label,
                        rotate=rotate,
                        service_account_id=service_account_id,
                        zone_id=zone_id,
                    ),
                    IssueS3KeyRequest,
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
        return decode_response(response, IssuedS3Key)

    def revoke_s3_key(
        self,
        harbor_id: UUID,
        key_id: UUID,
        *,
        zone_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RevokedS3Key:
        """`DELETE /api/v1/harbors/{harbor_id}/s3-keys/{key_id}`."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/s3-keys/{key_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "key_id": encode_path_param("key_id", key_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "zone_id": zone_id,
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
        return decode_response(response, RevokedS3Key)

    def create_harbor_scoped_s3_key(
        self,
        harbor_id: UUID,
        *,
        permissions: list[str],
        scopes: list[ScopedBucketRequest],
        label: str | None | Unset = UNSET,
        zone_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IssuedScopedS3Key:
        """Issue a long-lived S3 key confined to one or more buckets (optionally to
        prefixes under each) and a chosen set of data-plane verbs shared across all
        of them.

        This is the "generate a scoped key" flow: rather than the caller bringing a
        service account, the console creates a dedicated, customer-owned one carrying
        exactly the requested grants and mints the key for it. The account is a normal
        service account — visible in IAM, deletable by the customer — so revoking the
        key is either revoking it or deleting the account. The grants are unanchored
        (not platform-owned), so the customer keeps full control of them.

        The route resolves exactly ONE gateway target (one zone, hence one Ceph
        `target.tenant`) for the whole request, so every bucket in `scopes` is
        granted under that same tenant. This is correct only because all requested
        buckets belong to that one resolved zone — the frontend must only ever offer
        same-zone buckets in the picker. See [`scoped_bucket_paths`].

        If anything after the account is created fails, the account is torn down
        best-effort so a half-provisioned identity is not left behind.

        :param permissions: The S3 verbs to grant, shared across every bucket in `scopes`, as permission keys (e.g. `bucket:read_objects`). Must be a non-empty subset of the data-plane verbs; control-plane verbs are refused.
        :param scopes: The buckets (and, per bucket, optional prefixes within it) the key is confined to. At least one is required. Every bucket here is resolved under the SAME gateway target (see `issue_scoped_s3_key`'s doc comment) -- one zone, one Ceph tenant -- so they must all live in that one zone; the frontend enforces this by only offering same-zone buckets."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/scoped-s3-keys",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    IssueScopedS3KeyRequest(
                        label=label,
                        permissions=permissions,
                        scopes=scopes,
                        zone_id=zone_id,
                    ),
                    IssueScopedS3KeyRequest,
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
        return decode_response(response, IssuedScopedS3Key)


class S3LongLivedKeysWithRawResponse:
    """The methods of :class:`S3LongLivedKeys`, returning an :class:`APIResponse`."""

    def __init__(self, resource: S3LongLivedKeys) -> None:
        self.list_harbor_s3_keys = to_raw_response_wrapper(resource.list_harbor_s3_keys)
        self.create_harbor_s3_key = to_raw_response_wrapper(
            resource.create_harbor_s3_key
        )
        self.revoke_s3_key = to_raw_response_wrapper(resource.revoke_s3_key)
        self.create_harbor_scoped_s3_key = to_raw_response_wrapper(
            resource.create_harbor_scoped_s3_key
        )
