# this file is @generated
"""Iceberg delete schema API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    encode_path_param,
)


class AsyncIcebergDeleteSchema(ApiBaseAsync):
    """Iceberg delete schema API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIcebergDeleteSchemaWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergDeleteSchemaWithRawResponse(self)

    async def delete_data_container_iceberg_schema(
        self,
        data_container_id: UUID,
        schema_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "schema_name": schema_name,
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


class AsyncIcebergDeleteSchemaWithRawResponse:
    """The methods of :class:`AsyncIcebergDeleteSchema`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergDeleteSchema) -> None:
        self.delete_data_container_iceberg_schema = async_to_raw_response_wrapper(
            resource.delete_data_container_iceberg_schema
        )


class IcebergDeleteSchema(ApiBaseSync):
    """Iceberg delete schema API."""

    @property
    def with_raw_response(self) -> IcebergDeleteSchemaWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergDeleteSchemaWithRawResponse(self)

    def delete_data_container_iceberg_schema(
        self,
        data_container_id: UUID,
        schema_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "schema_name": schema_name,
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


class IcebergDeleteSchemaWithRawResponse:
    """The methods of :class:`IcebergDeleteSchema`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergDeleteSchema) -> None:
        self.delete_data_container_iceberg_schema = to_raw_response_wrapper(
            resource.delete_data_container_iceberg_schema
        )
