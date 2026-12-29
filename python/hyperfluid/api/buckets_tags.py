# this file is @generated
"""Buckets tags API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BucketTagInput,
    BucketTagsView,
    SetBucketTagsRequest,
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
)

if t.TYPE_CHECKING:
    from ..models import (
        BucketTagInputParam,
    )


class AsyncBucketsTags(ApiBaseAsync):
    """Buckets tags API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncBucketsTagsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncBucketsTagsWithRawResponse(self)

    async def update(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        tags: t.Sequence[BucketTagInput | BucketTagInputParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketTagsView:
        """Replaces the bucket's tag set. The answer comes once the storage backend
        holds it, so the returned view is the applied one.

        :param tags: The bucket's tags, checked as the creation checks them: at most 49 (the platform's ownership tag takes the 50th), no key under the reserved prefix or `aws:`, no key twice. `[]` removes them, as `DELETE …/tags` does."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/tags",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    SetBucketTagsRequest(
                        tags=tags,
                    ),
                    SetBucketTagsRequest,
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
        return decode_response(response, BucketTagsView)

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
        """Removes the bucket's tags. With the zone's tagging available the tag set
        is emptied; with it unavailable (a create-time tag set the zone refused)
        the setting is removed altogether, so the bucket's other changes stop
        waiting on it."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/tags",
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


class AsyncBucketsTagsWithRawResponse:
    """The methods of :class:`AsyncBucketsTags`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncBucketsTags) -> None:
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class BucketsTags(ApiBaseSync):
    """Buckets tags API."""

    @property
    def with_raw_response(self) -> BucketsTagsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return BucketsTagsWithRawResponse(self)

    def update(
        self,
        harbor_id: UUID,
        bucket_name: str,
        *,
        tags: t.Sequence[BucketTagInput | BucketTagInputParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BucketTagsView:
        """Replaces the bucket's tag set. The answer comes once the storage backend
        holds it, so the returned view is the applied one.

        :param tags: The bucket's tags, checked as the creation checks them: at most 49 (the platform's ownership tag takes the 50th), no key under the reserved prefix or `aws:`, no key twice. `[]` removes them, as `DELETE …/tags` does."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/tags",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "bucket_name": bucket_name,
                },
                json_body=to_json_value(
                    SetBucketTagsRequest(
                        tags=tags,
                    ),
                    SetBucketTagsRequest,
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
        return decode_response(response, BucketTagsView)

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
        """Removes the bucket's tags. With the zone's tagging available the tag set
        is emptied; with it unavailable (a create-time tag set the zone refused)
        the setting is removed altogether, so the bucket's other changes stop
        waiting on it."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/buckets/{bucket_name}/tags",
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


class BucketsTagsWithRawResponse:
    """The methods of :class:`BucketsTags`, returning an :class:`APIResponse`."""

    def __init__(self, resource: BucketsTags) -> None:
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
