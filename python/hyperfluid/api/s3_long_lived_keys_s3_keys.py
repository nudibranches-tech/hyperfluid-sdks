# this file is @generated
"""S3 long lived keys s3 keys API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    IssuedS3Key,
    IssueS3KeyRequest,
    RevokedS3Key,
    S3KeyListEntry,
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

if t.TYPE_CHECKING:
    pass


class AsyncS3LongLivedKeysS3Keys(ApiBaseAsync):
    """S3 long lived keys s3 keys API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncS3LongLivedKeysS3KeysWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncS3LongLivedKeysS3KeysWithRawResponse(self)

    async def list(
        self,
        harbor_id: UUID,
        *,
        zone_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[S3KeyListEntry]:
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

    async def create(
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

    async def revoke(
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


class AsyncS3LongLivedKeysS3KeysWithRawResponse:
    """The methods of :class:`AsyncS3LongLivedKeysS3Keys`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncS3LongLivedKeysS3Keys) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.revoke = async_to_raw_response_wrapper(resource.revoke)


class S3LongLivedKeysS3Keys(ApiBaseSync):
    """S3 long lived keys s3 keys API."""

    @property
    def with_raw_response(self) -> S3LongLivedKeysS3KeysWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return S3LongLivedKeysS3KeysWithRawResponse(self)

    def list(
        self,
        harbor_id: UUID,
        *,
        zone_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[S3KeyListEntry]:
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

    def create(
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

    def revoke(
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


class S3LongLivedKeysS3KeysWithRawResponse:
    """The methods of :class:`S3LongLivedKeysS3Keys`, returning an :class:`APIResponse`."""

    def __init__(self, resource: S3LongLivedKeysS3Keys) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.revoke = to_raw_response_wrapper(resource.revoke)
