# this file is @generated
"""Super catalog exposure handlers API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CatalogExposureResponse,
    ExposedTableRef,
    ExposureMode,
    ExposureModeLiteral,
    UpdateCatalogExposureRequestBody,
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
        ExposedTableRefParam,
    )


class AsyncSuperCatalogExposureHandlers(ApiBaseAsync):
    """Super catalog exposure handlers API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSuperCatalogExposureHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSuperCatalogExposureHandlersWithRawResponse(self)

    async def retrieve_data_dock_catalog_exposure(
        self,
        data_dock_id: UUID,
        catalog_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogExposureResponse:
        """`GET /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure",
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
        return decode_response(response, CatalogExposureResponse)

    async def update_data_dock_catalog_exposure(
        self,
        data_dock_id: UUID,
        catalog_name: str,
        *,
        exposure_mode: ExposureMode | ExposureModeLiteral,
        tables: t.Sequence[ExposedTableRef | ExposedTableRefParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure`.

        :param tables: Allowlist applied when `exposure_mode` is `selected`; ignored (and cleared) when `all`."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                    "catalog_name": catalog_name,
                },
                json_body=to_json_value(
                    UpdateCatalogExposureRequestBody(
                        exposure_mode=exposure_mode,
                        tables=tables,
                    ),
                    UpdateCatalogExposureRequestBody,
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


class AsyncSuperCatalogExposureHandlersWithRawResponse:
    """The methods of :class:`AsyncSuperCatalogExposureHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSuperCatalogExposureHandlers) -> None:
        self.retrieve_data_dock_catalog_exposure = async_to_raw_response_wrapper(
            resource.retrieve_data_dock_catalog_exposure
        )
        self.update_data_dock_catalog_exposure = async_to_raw_response_wrapper(
            resource.update_data_dock_catalog_exposure
        )


class SuperCatalogExposureHandlers(ApiBaseSync):
    """Super catalog exposure handlers API."""

    @property
    def with_raw_response(self) -> SuperCatalogExposureHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SuperCatalogExposureHandlersWithRawResponse(self)

    def retrieve_data_dock_catalog_exposure(
        self,
        data_dock_id: UUID,
        catalog_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogExposureResponse:
        """`GET /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure",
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
        return decode_response(response, CatalogExposureResponse)

    def update_data_dock_catalog_exposure(
        self,
        data_dock_id: UUID,
        catalog_name: str,
        *,
        exposure_mode: ExposureMode | ExposureModeLiteral,
        tables: t.Sequence[ExposedTableRef | ExposedTableRefParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure`.

        :param tables: Allowlist applied when `exposure_mode` is `selected`; ignored (and cleared) when `all`."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                    "catalog_name": catalog_name,
                },
                json_body=to_json_value(
                    UpdateCatalogExposureRequestBody(
                        exposure_mode=exposure_mode,
                        tables=tables,
                    ),
                    UpdateCatalogExposureRequestBody,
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


class SuperCatalogExposureHandlersWithRawResponse:
    """The methods of :class:`SuperCatalogExposureHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SuperCatalogExposureHandlers) -> None:
        self.retrieve_data_dock_catalog_exposure = to_raw_response_wrapper(
            resource.retrieve_data_dock_catalog_exposure
        )
        self.update_data_dock_catalog_exposure = to_raw_response_wrapper(
            resource.update_data_dock_catalog_exposure
        )
