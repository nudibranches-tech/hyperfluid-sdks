# this file is @generated
"""Iceberg get tables API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    IcebergTableResponseData,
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


class AsyncIcebergGetTables(ApiBaseAsync):
    """Iceberg get tables API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIcebergGetTablesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergGetTablesWithRawResponse(self)

    async def list_data_container_iceberg_tables(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[IcebergTableResponseData]:
        """`GET /api/v1/data-containers/iceberg/{data_container_id}/tables`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/iceberg/{data_container_id}/tables",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, list[IcebergTableResponseData])


class AsyncIcebergGetTablesWithRawResponse:
    """The methods of :class:`AsyncIcebergGetTables`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergGetTables) -> None:
        self.list_data_container_iceberg_tables = async_to_raw_response_wrapper(
            resource.list_data_container_iceberg_tables
        )


class IcebergGetTables(ApiBaseSync):
    """Iceberg get tables API."""

    @property
    def with_raw_response(self) -> IcebergGetTablesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergGetTablesWithRawResponse(self)

    def list_data_container_iceberg_tables(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[IcebergTableResponseData]:
        """`GET /api/v1/data-containers/iceberg/{data_container_id}/tables`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/iceberg/{data_container_id}/tables",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, list[IcebergTableResponseData])


class IcebergGetTablesWithRawResponse:
    """The methods of :class:`IcebergGetTables`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergGetTables) -> None:
        self.list_data_container_iceberg_tables = to_raw_response_wrapper(
            resource.list_data_container_iceberg_tables
        )
