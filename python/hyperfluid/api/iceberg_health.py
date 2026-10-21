# this file is @generated
"""Iceberg health API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    IcebergHealthReport,
    IcebergTableHealth,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_optional_response,
    decode_response,
    encode_path_param,
)
from .iceberg_health_scan_api import (
    AsyncIcebergHealthScanApi,
    AsyncIcebergHealthScanApiWithRawResponse,
    IcebergHealthScanApi,
    IcebergHealthScanApiWithRawResponse,
)


class AsyncIcebergHealth(ApiBaseAsync):
    """Iceberg health API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIcebergHealthWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergHealthWithRawResponse(self)

    @functools.cached_property
    def scan(self) -> AsyncIcebergHealthScanApi:
        """The scan API."""
        return AsyncIcebergHealthScanApi(self._cfg, self._httpx_client)

    async def check_health(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergHealthReport:
        """Every measured table in the catalog, graded, worst first.

        Returns an empty report rather than a 404 for a catalog nobody has scanned:
        "no table has been measured yet" is a state the UI has a screen for, and it
        is the state every catalog starts in."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/health",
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
        return decode_response(response, IcebergHealthReport)

    async def retrieve_data_container_health_table(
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
    ) -> IcebergTableHealth | None:
        """One table's layout and grade, for its detail page.

        `null` for a table nobody has measured — which is a different answer from
        "this table is fine", and the page says so."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/health/tables/{schema_name}/{table_name}",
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
        return decode_optional_response(response, IcebergTableHealth)


class AsyncIcebergHealthWithRawResponse:
    """The methods of :class:`AsyncIcebergHealth`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergHealth) -> None:
        self._resource = resource
        self.check_health = async_to_raw_response_wrapper(resource.check_health)
        self.retrieve_data_container_health_table = async_to_raw_response_wrapper(
            resource.retrieve_data_container_health_table
        )

    @property
    def scan(self) -> AsyncIcebergHealthScanApiWithRawResponse:
        """The scan API."""
        return AsyncIcebergHealthScanApiWithRawResponse(self._resource.scan)


class IcebergHealth(ApiBaseSync):
    """Iceberg health API."""

    @property
    def with_raw_response(self) -> IcebergHealthWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergHealthWithRawResponse(self)

    @functools.cached_property
    def scan(self) -> IcebergHealthScanApi:
        """The scan API."""
        return IcebergHealthScanApi(self._cfg, self._httpx_client)

    def check_health(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergHealthReport:
        """Every measured table in the catalog, graded, worst first.

        Returns an empty report rather than a 404 for a catalog nobody has scanned:
        "no table has been measured yet" is a state the UI has a screen for, and it
        is the state every catalog starts in."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/health",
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
        return decode_response(response, IcebergHealthReport)

    def retrieve_data_container_health_table(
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
    ) -> IcebergTableHealth | None:
        """One table's layout and grade, for its detail page.

        `null` for a table nobody has measured — which is a different answer from
        "this table is fine", and the page says so."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/health/tables/{schema_name}/{table_name}",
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
        return decode_optional_response(response, IcebergTableHealth)


class IcebergHealthWithRawResponse:
    """The methods of :class:`IcebergHealth`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergHealth) -> None:
        self._resource = resource
        self.check_health = to_raw_response_wrapper(resource.check_health)
        self.retrieve_data_container_health_table = to_raw_response_wrapper(
            resource.retrieve_data_container_health_table
        )

    @property
    def scan(self) -> IcebergHealthScanApiWithRawResponse:
        """The scan API."""
        return IcebergHealthScanApiWithRawResponse(self._resource.scan)
