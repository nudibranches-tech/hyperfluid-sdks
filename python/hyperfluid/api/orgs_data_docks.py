# this file is @generated
"""Orgs data docks API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DataDock,
    RefreshDataDocksResponse,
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


class AsyncOrgsDataDocks(ApiBaseAsync):
    """Orgs data docks API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOrgsDataDocksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOrgsDataDocksWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        slug: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[DataDock]:
        """`GET /api/v1/orgs/{organization_id}/data-docks`.

        :param slug: Filter by exact data dock slug (slugs are unique within a harbor)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/data-docks",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "slug": slug,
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
        return decode_response(response, list[DataDock])

    async def refresh(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RefreshDataDocksResponse:
        """`POST /api/v1/orgs/{organization_id}/data-docks/refresh`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/data-docks/refresh",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, RefreshDataDocksResponse)


class AsyncOrgsDataDocksWithRawResponse:
    """The methods of :class:`AsyncOrgsDataDocks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOrgsDataDocks) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.refresh = async_to_raw_response_wrapper(resource.refresh)


class OrgsDataDocks(ApiBaseSync):
    """Orgs data docks API."""

    @property
    def with_raw_response(self) -> OrgsDataDocksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OrgsDataDocksWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        slug: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[DataDock]:
        """`GET /api/v1/orgs/{organization_id}/data-docks`.

        :param slug: Filter by exact data dock slug (slugs are unique within a harbor)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/data-docks",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "slug": slug,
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
        return decode_response(response, list[DataDock])

    def refresh(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RefreshDataDocksResponse:
        """`POST /api/v1/orgs/{organization_id}/data-docks/refresh`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/data-docks/refresh",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, RefreshDataDocksResponse)


class OrgsDataDocksWithRawResponse:
    """The methods of :class:`OrgsDataDocks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: OrgsDataDocks) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.refresh = to_raw_response_wrapper(resource.refresh)
