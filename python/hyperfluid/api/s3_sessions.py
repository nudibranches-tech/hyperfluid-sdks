# this file is @generated
"""S3 sessions API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    S3SessionCredentials,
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


class AsyncS3Sessions(ApiBaseAsync):
    """S3 sessions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncS3SessionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncS3SessionsWithRawResponse(self)

    async def create(
        self,
        harbor_id: UUID,
        *,
        zone_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> S3SessionCredentials:
        """`POST /api/v1/harbors/{harbor_id}/s3-sessions`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/s3-sessions",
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
        return decode_response(response, S3SessionCredentials)


class AsyncS3SessionsWithRawResponse:
    """The methods of :class:`AsyncS3Sessions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncS3Sessions) -> None:
        self.create = async_to_raw_response_wrapper(resource.create)


class S3Sessions(ApiBaseSync):
    """S3 sessions API."""

    @property
    def with_raw_response(self) -> S3SessionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return S3SessionsWithRawResponse(self)

    def create(
        self,
        harbor_id: UUID,
        *,
        zone_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> S3SessionCredentials:
        """`POST /api/v1/harbors/{harbor_id}/s3-sessions`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/s3-sessions",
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
        return decode_response(response, S3SessionCredentials)


class S3SessionsWithRawResponse:
    """The methods of :class:`S3Sessions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: S3Sessions) -> None:
        self.create = to_raw_response_wrapper(resource.create)
