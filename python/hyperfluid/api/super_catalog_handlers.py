# this file is @generated
"""Super catalog handlers API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateDataDockCatalogRequest,
    CreateDataDockCatalogResponse,
    DataDockCatalogInfo,
    DataDockCatalogKind,
    DataDockCatalogKindLiteral,
    PatchDataDockCatalogRequest,
    WorkloadEgress,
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
        WorkloadEgressParam,
    )


class AsyncSuperCatalogHandlers(ApiBaseAsync):
    """Super catalog handlers API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSuperCatalogHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSuperCatalogHandlersWithRawResponse(self)

    async def list_data_dock_catalogs(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[DataDockCatalogInfo]:
        """`GET /api/v1/data-docks/{data_dock_id}/catalogs`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/catalogs",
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
        return decode_response(response, list[DataDockCatalogInfo])

    async def create_data_dock_catalog(
        self,
        data_dock_id: UUID,
        *,
        kind: DataDockCatalogKind | DataDockCatalogKindLiteral,
        name: str,
        bucket_name: str | None | Unset = UNSET,
        connection_secret_name: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        managed_postgresql_user_id: UUID | None | Unset = UNSET,
        scaffold_medallion_schemas: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreateDataDockCatalogResponse:
        """`POST /api/v1/data-docks/{data_dock_id}/catalogs`.

        :param bucket_name: `HFBucket` name that backs the Iceberg warehouse. Required when `kind = Iceberg`; ignored for all other kinds.
        :param connection_secret_name: Organization secret holding the JSON credential bundle for a catalog pointing at an **external** system. Required for every connector kind the registry has a descriptor for, unless the kind is `Postgresql` and `managed_postgresql_user_id` is given instead.
        :param managed_postgresql_user_id: Managed PostgreSQL user whose credentials back the catalog. Valid **only** when `kind = Postgresql`, where it is one of the two accepted credential sources (the other being `connection_secret_name`); passing it for any other kind is a 400 rather than being ignored, so a mistargeted request fails loudly instead of silently producing an unconfigured catalog.
        :param name: Catalog name, an RFC1123 DNS label: lowercase alphanumeric + hyphens, no leading/trailing hyphens, ≤ 63 characters.
        :param scaffold_medallion_schemas: Create the `bronze`, `silver` and `gold` medallion schemas once the catalog is Ready (`false` when absent). Iceberg only: `true` for any other kind is a 400."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-docks/{data_dock_id}/catalogs",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateDataDockCatalogRequest(
                        bucket_name=bucket_name,
                        connection_secret_name=connection_secret_name,
                        egress=egress,
                        kind=kind,
                        managed_postgresql_user_id=managed_postgresql_user_id,
                        name=name,
                        scaffold_medallion_schemas=scaffold_medallion_schemas,
                    ),
                    CreateDataDockCatalogRequest,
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
        return decode_response(response, CreateDataDockCatalogResponse)

    async def delete_data_dock_catalog(
        self,
        data_dock_id: UUID,
        catalog_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                    "catalog_name": catalog_name,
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

    async def update_data_dock_catalog(
        self,
        data_dock_id: UUID,
        catalog_name: str,
        *,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockCatalogInfo:
        """`PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                    "catalog_name": catalog_name,
                },
                json_body=to_json_value(
                    PatchDataDockCatalogRequest(
                        egress=egress,
                    ),
                    PatchDataDockCatalogRequest,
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
        return decode_response(response, DataDockCatalogInfo)


class AsyncSuperCatalogHandlersWithRawResponse:
    """The methods of :class:`AsyncSuperCatalogHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSuperCatalogHandlers) -> None:
        self.list_data_dock_catalogs = async_to_raw_response_wrapper(
            resource.list_data_dock_catalogs
        )
        self.create_data_dock_catalog = async_to_raw_response_wrapper(
            resource.create_data_dock_catalog
        )
        self.delete_data_dock_catalog = async_to_raw_response_wrapper(
            resource.delete_data_dock_catalog
        )
        self.update_data_dock_catalog = async_to_raw_response_wrapper(
            resource.update_data_dock_catalog
        )


class SuperCatalogHandlers(ApiBaseSync):
    """Super catalog handlers API."""

    @property
    def with_raw_response(self) -> SuperCatalogHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SuperCatalogHandlersWithRawResponse(self)

    def list_data_dock_catalogs(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[DataDockCatalogInfo]:
        """`GET /api/v1/data-docks/{data_dock_id}/catalogs`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/catalogs",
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
        return decode_response(response, list[DataDockCatalogInfo])

    def create_data_dock_catalog(
        self,
        data_dock_id: UUID,
        *,
        kind: DataDockCatalogKind | DataDockCatalogKindLiteral,
        name: str,
        bucket_name: str | None | Unset = UNSET,
        connection_secret_name: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        managed_postgresql_user_id: UUID | None | Unset = UNSET,
        scaffold_medallion_schemas: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreateDataDockCatalogResponse:
        """`POST /api/v1/data-docks/{data_dock_id}/catalogs`.

        :param bucket_name: `HFBucket` name that backs the Iceberg warehouse. Required when `kind = Iceberg`; ignored for all other kinds.
        :param connection_secret_name: Organization secret holding the JSON credential bundle for a catalog pointing at an **external** system. Required for every connector kind the registry has a descriptor for, unless the kind is `Postgresql` and `managed_postgresql_user_id` is given instead.
        :param managed_postgresql_user_id: Managed PostgreSQL user whose credentials back the catalog. Valid **only** when `kind = Postgresql`, where it is one of the two accepted credential sources (the other being `connection_secret_name`); passing it for any other kind is a 400 rather than being ignored, so a mistargeted request fails loudly instead of silently producing an unconfigured catalog.
        :param name: Catalog name, an RFC1123 DNS label: lowercase alphanumeric + hyphens, no leading/trailing hyphens, ≤ 63 characters.
        :param scaffold_medallion_schemas: Create the `bronze`, `silver` and `gold` medallion schemas once the catalog is Ready (`false` when absent). Iceberg only: `true` for any other kind is a 400."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-docks/{data_dock_id}/catalogs",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateDataDockCatalogRequest(
                        bucket_name=bucket_name,
                        connection_secret_name=connection_secret_name,
                        egress=egress,
                        kind=kind,
                        managed_postgresql_user_id=managed_postgresql_user_id,
                        name=name,
                        scaffold_medallion_schemas=scaffold_medallion_schemas,
                    ),
                    CreateDataDockCatalogRequest,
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
        return decode_response(response, CreateDataDockCatalogResponse)

    def delete_data_dock_catalog(
        self,
        data_dock_id: UUID,
        catalog_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                    "catalog_name": catalog_name,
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

    def update_data_dock_catalog(
        self,
        data_dock_id: UUID,
        catalog_name: str,
        *,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockCatalogInfo:
        """`PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                    "catalog_name": catalog_name,
                },
                json_body=to_json_value(
                    PatchDataDockCatalogRequest(
                        egress=egress,
                    ),
                    PatchDataDockCatalogRequest,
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
        return decode_response(response, DataDockCatalogInfo)


class SuperCatalogHandlersWithRawResponse:
    """The methods of :class:`SuperCatalogHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SuperCatalogHandlers) -> None:
        self.list_data_dock_catalogs = to_raw_response_wrapper(
            resource.list_data_dock_catalogs
        )
        self.create_data_dock_catalog = to_raw_response_wrapper(
            resource.create_data_dock_catalog
        )
        self.delete_data_dock_catalog = to_raw_response_wrapper(
            resource.delete_data_dock_catalog
        )
        self.update_data_dock_catalog = to_raw_response_wrapper(
            resource.update_data_dock_catalog
        )
