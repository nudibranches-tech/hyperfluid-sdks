# this file is @generated
"""Data docks API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateDataDockRequestBody,
    DataDockExternalResponseData,
    DataDockKindRequest,
    TrinoMetadata,
    UpdateDataDockRequest,
    UpdateDataDockRequestKind,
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


class AsyncDataDocks(ApiBaseAsync):
    """Data docks API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDataDocksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDataDocksWithRawResponse(self)

    async def create_crd(
        self,
        *,
        connection_kind: DataDockKindRequest,
        harbor_id: UUID,
        name: str,
        slug: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockExternalResponseData:
        """`POST /api/v1/data-docks/crd`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-docks/crd",
                json_body=to_json_value(
                    CreateDataDockRequestBody(
                        connection_kind=connection_kind,
                        harbor_id=harbor_id,
                        name=name,
                        slug=slug,
                    ),
                    CreateDataDockRequestBody,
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
        return decode_response(response, DataDockExternalResponseData)

    async def update(
        self,
        data_dock_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        kind: UpdateDataDockRequestKind | None | Unset = UNSET,
        refresh_interval: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockExternalResponseData:
        """`PATCH /api/v1/data-docks/{data_dock_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/data-docks/{data_dock_id}",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateDataDockRequest(
                        description=description,
                        kind=kind,
                        refresh_interval=refresh_interval,
                    ),
                    UpdateDataDockRequest,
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
        return decode_response(response, DataDockExternalResponseData)

    async def retrieve_catalog(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TrinoMetadata:
        """`GET /api/v1/data-docks/{data_dock_id}/catalog`."""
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

    async def refresh_catalog(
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

    async def delete_crd(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-docks/{data_dock_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-docks/{data_dock_id}/crd",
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

    async def sleep(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/data-docks/{data_dock_id}/sleep`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-docks/{data_dock_id}/sleep",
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

    async def wake_up(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/data-docks/{data_dock_id}/wake-up`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-docks/{data_dock_id}/wake-up",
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


class AsyncDataDocksWithRawResponse:
    """The methods of :class:`AsyncDataDocks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDataDocks) -> None:
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.retrieve_catalog = async_to_raw_response_wrapper(resource.retrieve_catalog)
        self.refresh_catalog = async_to_raw_response_wrapper(resource.refresh_catalog)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.sleep = async_to_raw_response_wrapper(resource.sleep)
        self.wake_up = async_to_raw_response_wrapper(resource.wake_up)


class DataDocks(ApiBaseSync):
    """Data docks API."""

    @property
    def with_raw_response(self) -> DataDocksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DataDocksWithRawResponse(self)

    def create_crd(
        self,
        *,
        connection_kind: DataDockKindRequest,
        harbor_id: UUID,
        name: str,
        slug: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockExternalResponseData:
        """`POST /api/v1/data-docks/crd`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-docks/crd",
                json_body=to_json_value(
                    CreateDataDockRequestBody(
                        connection_kind=connection_kind,
                        harbor_id=harbor_id,
                        name=name,
                        slug=slug,
                    ),
                    CreateDataDockRequestBody,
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
        return decode_response(response, DataDockExternalResponseData)

    def update(
        self,
        data_dock_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        kind: UpdateDataDockRequestKind | None | Unset = UNSET,
        refresh_interval: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockExternalResponseData:
        """`PATCH /api/v1/data-docks/{data_dock_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/data-docks/{data_dock_id}",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateDataDockRequest(
                        description=description,
                        kind=kind,
                        refresh_interval=refresh_interval,
                    ),
                    UpdateDataDockRequest,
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
        return decode_response(response, DataDockExternalResponseData)

    def retrieve_catalog(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TrinoMetadata:
        """`GET /api/v1/data-docks/{data_dock_id}/catalog`."""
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

    def refresh_catalog(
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

    def delete_crd(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-docks/{data_dock_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-docks/{data_dock_id}/crd",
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

    def sleep(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/data-docks/{data_dock_id}/sleep`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-docks/{data_dock_id}/sleep",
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

    def wake_up(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/data-docks/{data_dock_id}/wake-up`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-docks/{data_dock_id}/wake-up",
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


class DataDocksWithRawResponse:
    """The methods of :class:`DataDocks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DataDocks) -> None:
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.update = to_raw_response_wrapper(resource.update)
        self.retrieve_catalog = to_raw_response_wrapper(resource.retrieve_catalog)
        self.refresh_catalog = to_raw_response_wrapper(resource.refresh_catalog)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.sleep = to_raw_response_wrapper(resource.sleep)
        self.wake_up = to_raw_response_wrapper(resource.wake_up)
