# this file is @generated
"""Iceberg get table columns API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    IcebergColumnDefinition,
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


class AsyncIcebergGetTableColumns(ApiBaseAsync):
    """Iceberg get table columns API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIcebergGetTableColumnsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergGetTableColumnsWithRawResponse(self)

    async def list_data_container_iceberg_schema_table_columns(
        self,
        data_container_id: UUID,
        schema_name: str,
        table_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[IcebergColumnDefinition]:
        """Returns the live column definitions for a Trino table, formatted so the
        "Adopt as CRD" UI flow can prefill its editor and POST straight into the
        structured `create_table` endpoint. Lives separately from `get_tables` so
        the expensive per-column introspection isn't paid on every list refresh."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}/tables/{table_name}/columns",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "schema_name": schema_name,
                    "table_name": table_name,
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
        return decode_response(response, list[IcebergColumnDefinition])


class AsyncIcebergGetTableColumnsWithRawResponse:
    """The methods of :class:`AsyncIcebergGetTableColumns`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergGetTableColumns) -> None:
        self.list_data_container_iceberg_schema_table_columns = (
            async_to_raw_response_wrapper(
                resource.list_data_container_iceberg_schema_table_columns
            )
        )


class IcebergGetTableColumns(ApiBaseSync):
    """Iceberg get table columns API."""

    @property
    def with_raw_response(self) -> IcebergGetTableColumnsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergGetTableColumnsWithRawResponse(self)

    def list_data_container_iceberg_schema_table_columns(
        self,
        data_container_id: UUID,
        schema_name: str,
        table_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[IcebergColumnDefinition]:
        """Returns the live column definitions for a Trino table, formatted so the
        "Adopt as CRD" UI flow can prefill its editor and POST straight into the
        structured `create_table` endpoint. Lives separately from `get_tables` so
        the expensive per-column introspection isn't paid on every list refresh."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}/tables/{table_name}/columns",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "schema_name": schema_name,
                    "table_name": table_name,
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
        return decode_response(response, list[IcebergColumnDefinition])


class IcebergGetTableColumnsWithRawResponse:
    """The methods of :class:`IcebergGetTableColumns`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergGetTableColumns) -> None:
        self.list_data_container_iceberg_schema_table_columns = to_raw_response_wrapper(
            resource.list_data_container_iceberg_schema_table_columns
        )
