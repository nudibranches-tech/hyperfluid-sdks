# this file is @generated
"""Unified catalog API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    UnifiedCatalogResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    serialize_query_params,
)


class AsyncUnifiedCatalog(ApiBaseAsync):
    """Unified catalog API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncUnifiedCatalogWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncUnifiedCatalogWithRawResponse(self)

    async def retrieve(
        self,
        *,
        harbor_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UnifiedCatalogResponse:
        """Get unified catalog of all tables from Trino DataDocks

        :param harbor_id: Optional harbor ID to filter data docks by environment"""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/unified-catalog",
                query_params=serialize_query_params(
                    {
                        "harbor_id": harbor_id,
                    },
                ),
                security=[["api_key"]],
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
        return decode_response(response, UnifiedCatalogResponse)


class AsyncUnifiedCatalogWithRawResponse:
    """The methods of :class:`AsyncUnifiedCatalog`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncUnifiedCatalog) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)


class UnifiedCatalog(ApiBaseSync):
    """Unified catalog API."""

    @property
    def with_raw_response(self) -> UnifiedCatalogWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return UnifiedCatalogWithRawResponse(self)

    def retrieve(
        self,
        *,
        harbor_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UnifiedCatalogResponse:
        """Get unified catalog of all tables from Trino DataDocks

        :param harbor_id: Optional harbor ID to filter data docks by environment"""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/unified-catalog",
                query_params=serialize_query_params(
                    {
                        "harbor_id": harbor_id,
                    },
                ),
                security=[["api_key"]],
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
        return decode_response(response, UnifiedCatalogResponse)


class UnifiedCatalogWithRawResponse:
    """The methods of :class:`UnifiedCatalog`, returning an :class:`APIResponse`."""

    def __init__(self, resource: UnifiedCatalog) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
