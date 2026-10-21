# this file is @generated
"""Data docks catalog API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    TrinoMetadata,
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
)


class AsyncDataDocksCatalog(ApiBaseAsync):
    """Data docks catalog API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDataDocksCatalogWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDataDocksCatalogWithRawResponse(self)

    async def retrieve(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TrinoMetadata:
        """The part of the stored catalog the caller may see on the dock."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/catalog",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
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
        return decode_response(response, TrinoMetadata)

    async def refresh(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/data-docks/{data_dock_id}/catalog/refresh`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-docks/{data_dock_id}/catalog/refresh",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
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


class AsyncDataDocksCatalogWithRawResponse:
    """The methods of :class:`AsyncDataDocksCatalog`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDataDocksCatalog) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.refresh = async_to_raw_response_wrapper(resource.refresh)


class DataDocksCatalog(ApiBaseSync):
    """Data docks catalog API."""

    @property
    def with_raw_response(self) -> DataDocksCatalogWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DataDocksCatalogWithRawResponse(self)

    def retrieve(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TrinoMetadata:
        """The part of the stored catalog the caller may see on the dock."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/catalog",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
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
        return decode_response(response, TrinoMetadata)

    def refresh(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/data-docks/{data_dock_id}/catalog/refresh`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-docks/{data_dock_id}/catalog/refresh",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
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


class DataDocksCatalogWithRawResponse:
    """The methods of :class:`DataDocksCatalog`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DataDocksCatalog) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.refresh = to_raw_response_wrapper(resource.refresh)
