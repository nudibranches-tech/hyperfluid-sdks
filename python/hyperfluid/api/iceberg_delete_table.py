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
        """Drops an Iceberg table and removes every trace of it the console owns:
        the Trino table itself, the declarative `TrinoTable` CRD (when the table
        was declared rather than ad-hoc) and the DB metadata row.

        Addressed by `(schema_name, table_name)` rather than a UUID because the
        list endpoint synthesizes rows for CRD-declared tables that have no DB
        row yet — those carry a nil id and would be undeletable by id.

        The `DROP TABLE` runs first, as the user, so Trino/OPA enforce the
        caller's own privileges and a permission failure aborts before anything
        is unwound. The CRD is force-removed afterwards: its finalizer only
        drops the table when `reclaimPolicy: Delete`, and the table is already
        gone by then either way.

        That ordering is deliberate but not atomic: if the CRD removal fails
        after the DROP succeeded, the declaration outlives the table and the
        operator's drift reconciler recreates it *empty* within one
        `DRIFT_CHECK_INTERVAL`. The error message says so, because the user has
        to delete the `TrinoTable` object to make it stick. The reverse order
        would be worse: a caller whom OPA then refuses would have stripped the
        declaration off a table that is still standing, turning a governed table
        into an unmanaged one without ever holding the privilege to drop it."""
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
        """Drops an Iceberg table and removes every trace of it the console owns:
        the Trino table itself, the declarative `TrinoTable` CRD (when the table
        was declared rather than ad-hoc) and the DB metadata row.

        Addressed by `(schema_name, table_name)` rather than a UUID because the
        list endpoint synthesizes rows for CRD-declared tables that have no DB
        row yet — those carry a nil id and would be undeletable by id.

        The `DROP TABLE` runs first, as the user, so Trino/OPA enforce the
        caller's own privileges and a permission failure aborts before anything
        is unwound. The CRD is force-removed afterwards: its finalizer only
        drops the table when `reclaimPolicy: Delete`, and the table is already
        gone by then either way.

        That ordering is deliberate but not atomic: if the CRD removal fails
        after the DROP succeeded, the declaration outlives the table and the
        operator's drift reconciler recreates it *empty* within one
        `DRIFT_CHECK_INTERVAL`. The error message says so, because the user has
        to delete the `TrinoTable` object to make it stick. The reverse order
        would be worse: a caller whom OPA then refuses would have stripped the
        declaration off a table that is still standing, turning a governed table
        into an unmanaged one without ever holding the privilege to drop it."""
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
