# this file is @generated
"""Iceberg health scan API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    IcebergHealthScan,
    StartHealthScanResponse,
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


class AsyncIcebergHealthScanApi(ApiBaseAsync):
    """Iceberg health scan API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIcebergHealthScanApiWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergHealthScanApiWithRawResponse(self)

    async def create(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StartHealthScanResponse:
        """Measure every table in the catalog, now.

        Returns as soon as the scan row exists rather than when the walk finishes,
        because a catalog of a few thousand tables takes minutes and a request that
        blocks for minutes reads as a hung page. Poll `GET …/health/scan` for
        progress.

        The sweep runs with the DATA DOCK's introspection service account, not the
        caller's token. Who may ask for a sweep is settled by the route guard above;
        what a sweep may then read is a separate question, and the caller's bearer is
        the wrong answer to it — it expires in minutes while a sweep is budgeted for
        twenty, so a sweep of any catalog slow enough to matter would lose its
        credentials halfway and report the remainder as unmeasurable. It is also the
        identity the maintenance runner already writes health rows with, so the two
        now describe one catalog instead of two overlapping subsets of it."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/{data_container_id}/health/scan",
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
        return decode_response(response, StartHealthScanResponse)

    async def retrieve_latest(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergHealthScan | None:
        """The catalog's most recent sweep, running or finished."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/health/scan/latest",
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
        return decode_optional_response(response, IcebergHealthScan)


class AsyncIcebergHealthScanApiWithRawResponse:
    """The methods of :class:`AsyncIcebergHealthScanApi`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergHealthScanApi) -> None:
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve_latest = async_to_raw_response_wrapper(resource.retrieve_latest)


class IcebergHealthScanApi(ApiBaseSync):
    """Iceberg health scan API."""

    @property
    def with_raw_response(self) -> IcebergHealthScanApiWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergHealthScanApiWithRawResponse(self)

    def create(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StartHealthScanResponse:
        """Measure every table in the catalog, now.

        Returns as soon as the scan row exists rather than when the walk finishes,
        because a catalog of a few thousand tables takes minutes and a request that
        blocks for minutes reads as a hung page. Poll `GET …/health/scan` for
        progress.

        The sweep runs with the DATA DOCK's introspection service account, not the
        caller's token. Who may ask for a sweep is settled by the route guard above;
        what a sweep may then read is a separate question, and the caller's bearer is
        the wrong answer to it — it expires in minutes while a sweep is budgeted for
        twenty, so a sweep of any catalog slow enough to matter would lose its
        credentials halfway and report the remainder as unmeasurable. It is also the
        identity the maintenance runner already writes health rows with, so the two
        now describe one catalog instead of two overlapping subsets of it."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/{data_container_id}/health/scan",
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
        return decode_response(response, StartHealthScanResponse)

    def retrieve_latest(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergHealthScan | None:
        """The catalog's most recent sweep, running or finished."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/health/scan/latest",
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
        return decode_optional_response(response, IcebergHealthScan)


class IcebergHealthScanApiWithRawResponse:
    """The methods of :class:`IcebergHealthScanApi`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergHealthScanApi) -> None:
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve_latest = to_raw_response_wrapper(resource.retrieve_latest)
