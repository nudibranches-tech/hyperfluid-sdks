# this file is @generated
"""Iceberg get schemas API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    IcebergSchemaMetadata,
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


class AsyncIcebergGetSchemas(ApiBaseAsync):
    """Iceberg get schemas API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIcebergGetSchemasWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergGetSchemasWithRawResponse(self)

    async def list_data_container_iceberg_schemas(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[IcebergSchemaMetadata]:
        """`GET /api/v1/data-containers/iceberg/{data_container_id}/schemas`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/iceberg/{data_container_id}/schemas",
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
        return decode_response(response, list[IcebergSchemaMetadata])


class AsyncIcebergGetSchemasWithRawResponse:
    """The methods of :class:`AsyncIcebergGetSchemas`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergGetSchemas) -> None:
        self.list_data_container_iceberg_schemas = async_to_raw_response_wrapper(
            resource.list_data_container_iceberg_schemas
        )


class IcebergGetSchemas(ApiBaseSync):
    """Iceberg get schemas API."""

    @property
    def with_raw_response(self) -> IcebergGetSchemasWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergGetSchemasWithRawResponse(self)

    def list_data_container_iceberg_schemas(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[IcebergSchemaMetadata]:
        """`GET /api/v1/data-containers/iceberg/{data_container_id}/schemas`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/iceberg/{data_container_id}/schemas",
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
        return decode_response(response, list[IcebergSchemaMetadata])


class IcebergGetSchemasWithRawResponse:
    """The methods of :class:`IcebergGetSchemas`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergGetSchemas) -> None:
        self.list_data_container_iceberg_schemas = to_raw_response_wrapper(
            resource.list_data_container_iceberg_schemas
        )
