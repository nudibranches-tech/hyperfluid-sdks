# this file is @generated
"""Iceberg delete table API."""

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


class AsyncIcebergDeleteTable(ApiBaseAsync):
    """Iceberg delete table API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIcebergDeleteTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergDeleteTableWithRawResponse(self)

    async def delete_data_container_iceberg_schema_table(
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
    ) -> None:
        """Drops an Iceberg table and its declaration.

        Runs with the caller's own privileges: a refused drop changes nothing."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}/tables/{table_name}",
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


class AsyncIcebergDeleteTableWithRawResponse:
    """The methods of :class:`AsyncIcebergDeleteTable`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergDeleteTable) -> None:
        self.delete_data_container_iceberg_schema_table = async_to_raw_response_wrapper(
            resource.delete_data_container_iceberg_schema_table
        )


class IcebergDeleteTable(ApiBaseSync):
    """Iceberg delete table API."""

    @property
    def with_raw_response(self) -> IcebergDeleteTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergDeleteTableWithRawResponse(self)

    def delete_data_container_iceberg_schema_table(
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
    ) -> None:
        """Drops an Iceberg table and its declaration.

        Runs with the caller's own privileges: a refused drop changes nothing."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}/tables/{table_name}",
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


class IcebergDeleteTableWithRawResponse:
    """The methods of :class:`IcebergDeleteTable`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergDeleteTable) -> None:
        self.delete_data_container_iceberg_schema_table = to_raw_response_wrapper(
            resource.delete_data_container_iceberg_schema_table
        )
