# this file is @generated
"""Crate hf console inbound http handlers data containers iceberg clone table API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CloneIcebergTableRequestBody,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    encode_path_param,
)

if t.TYPE_CHECKING:
    pass


class AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable(
    ApiBaseAsync
):
    """Crate hf console inbound http handlers data containers iceberg clone table API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse(
            self
        )

    async def tables_clone_data_container_iceberg(
        self,
        data_container_id: UUID,
        *,
        source_schema_name: str,
        source_table_name: str,
        target_schema_name: str,
        target_table_name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/iceberg/{data_container_id}/tables/clone",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CloneIcebergTableRequestBody(
                        source_schema_name=source_schema_name,
                        source_table_name=source_table_name,
                        target_schema_name=target_schema_name,
                        target_table_name=target_table_name,
                    ),
                    CloneIcebergTableRequestBody,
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


class AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse:
    """The methods of :class:`AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable`, returning an :class:`APIResponse`."""

    def __init__(
        self,
        resource: AsyncCrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable,
    ) -> None:
        self.tables_clone_data_container_iceberg = async_to_raw_response_wrapper(
            resource.tables_clone_data_container_iceberg
        )


class CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable(ApiBaseSync):
    """Crate hf console inbound http handlers data containers iceberg clone table API."""

    @property
    def with_raw_response(
        self,
    ) -> (
        CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse
    ):
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse(
            self
        )

    def tables_clone_data_container_iceberg(
        self,
        data_container_id: UUID,
        *,
        source_schema_name: str,
        source_table_name: str,
        target_schema_name: str,
        target_table_name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/iceberg/{data_container_id}/tables/clone",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CloneIcebergTableRequestBody(
                        source_schema_name=source_schema_name,
                        source_table_name=source_table_name,
                        target_schema_name=target_schema_name,
                        target_table_name=target_table_name,
                    ),
                    CloneIcebergTableRequestBody,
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


class CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableWithRawResponse:
    """The methods of :class:`CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable`, returning an :class:`APIResponse`."""

    def __init__(
        self, resource: CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable
    ) -> None:
        self.tables_clone_data_container_iceberg = to_raw_response_wrapper(
            resource.tables_clone_data_container_iceberg
        )
