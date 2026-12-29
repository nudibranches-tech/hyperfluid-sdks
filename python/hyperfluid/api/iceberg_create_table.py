# this file is @generated
"""Iceberg create table API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateIcebergTableMetadataRequest,
    IcebergColumnDefinition,
    IcebergTableMetadata,
    MedallionTier,
    MedallionTierLiteral,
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

if t.TYPE_CHECKING:
    from ..models import (
        IcebergColumnDefinitionParam,
    )


class AsyncIcebergCreateTable(ApiBaseAsync):
    """Iceberg create table API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIcebergCreateTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergCreateTableWithRawResponse(self)

    async def create_data_container_iceberg_table(
        self,
        data_container_id: UUID,
        *,
        description: str,
        schema_id: UUID,
        table_name: str,
        columns: t.Sequence[IcebergColumnDefinition | IcebergColumnDefinitionParam]
        | None
        | Unset = UNSET,
        ddl_statement: str | None | Unset = UNSET,
        medallion_tier: MedallionTier | MedallionTierLiteral | None | Unset = UNSET,
        partition_by: list[str] | None | Unset = UNSET,
        primary_key: list[str] | None | Unset = UNSET,
        schema_name: str | None | Unset = UNSET,
        sort_order: list[str] | None | Unset = UNSET,
        table_properties: t.Any = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergTableMetadata:
        """`POST /api/v1/data-containers/iceberg/{data_container_id}/tables`.

        :param ddl_statement: Ignored: the DDL is rendered from `columns`.
        :param schema_id: The schema's `id` as listed. The nil id listed for a schema the console never registered is accepted along with `schema_name`.
        :param schema_name: Required when `schema_id` is nil, ignored otherwise."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/iceberg/{data_container_id}/tables",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateIcebergTableMetadataRequest(
                        columns=columns,
                        ddl_statement=ddl_statement,
                        description=description,
                        medallion_tier=medallion_tier,
                        partition_by=partition_by,
                        primary_key=primary_key,
                        schema_id=schema_id,
                        schema_name=schema_name,
                        sort_order=sort_order,
                        table_name=table_name,
                        table_properties=table_properties,
                    ),
                    CreateIcebergTableMetadataRequest,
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
        return decode_response(response, IcebergTableMetadata)


class AsyncIcebergCreateTableWithRawResponse:
    """The methods of :class:`AsyncIcebergCreateTable`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergCreateTable) -> None:
        self.create_data_container_iceberg_table = async_to_raw_response_wrapper(
            resource.create_data_container_iceberg_table
        )


class IcebergCreateTable(ApiBaseSync):
    """Iceberg create table API."""

    @property
    def with_raw_response(self) -> IcebergCreateTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergCreateTableWithRawResponse(self)

    def create_data_container_iceberg_table(
        self,
        data_container_id: UUID,
        *,
        description: str,
        schema_id: UUID,
        table_name: str,
        columns: t.Sequence[IcebergColumnDefinition | IcebergColumnDefinitionParam]
        | None
        | Unset = UNSET,
        ddl_statement: str | None | Unset = UNSET,
        medallion_tier: MedallionTier | MedallionTierLiteral | None | Unset = UNSET,
        partition_by: list[str] | None | Unset = UNSET,
        primary_key: list[str] | None | Unset = UNSET,
        schema_name: str | None | Unset = UNSET,
        sort_order: list[str] | None | Unset = UNSET,
        table_properties: t.Any = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergTableMetadata:
        """`POST /api/v1/data-containers/iceberg/{data_container_id}/tables`.

        :param ddl_statement: Ignored: the DDL is rendered from `columns`.
        :param schema_id: The schema's `id` as listed. The nil id listed for a schema the console never registered is accepted along with `schema_name`.
        :param schema_name: Required when `schema_id` is nil, ignored otherwise."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/iceberg/{data_container_id}/tables",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateIcebergTableMetadataRequest(
                        columns=columns,
                        ddl_statement=ddl_statement,
                        description=description,
                        medallion_tier=medallion_tier,
                        partition_by=partition_by,
                        primary_key=primary_key,
                        schema_id=schema_id,
                        schema_name=schema_name,
                        sort_order=sort_order,
                        table_name=table_name,
                        table_properties=table_properties,
                    ),
                    CreateIcebergTableMetadataRequest,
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
        return decode_response(response, IcebergTableMetadata)


class IcebergCreateTableWithRawResponse:
    """The methods of :class:`IcebergCreateTable`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergCreateTable) -> None:
        self.create_data_container_iceberg_table = to_raw_response_wrapper(
            resource.create_data_container_iceberg_table
        )
