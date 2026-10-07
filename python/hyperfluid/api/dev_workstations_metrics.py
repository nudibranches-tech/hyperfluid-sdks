# this file is @generated
"""Dev workstations metrics API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DevWorkstationMetrics,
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


class AsyncDevWorkstationsMetrics(ApiBaseAsync):
    """Dev workstations metrics API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsMetricsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsMetricsWithRawResponse(self)

    async def list_dev_workstation_metrics(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DevWorkstationMetrics:
        """`GET /api/dev/workstations/{id}/metrics`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/metrics",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, DevWorkstationMetrics)


class AsyncDevWorkstationsMetricsWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsMetrics`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsMetrics) -> None:
        self.list_dev_workstation_metrics = async_to_raw_response_wrapper(
            resource.list_dev_workstation_metrics
        )


class DevWorkstationsMetrics(ApiBaseSync):
    """Dev workstations metrics API."""

    @property
    def with_raw_response(self) -> DevWorkstationsMetricsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsMetricsWithRawResponse(self)

    def list_dev_workstation_metrics(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DevWorkstationMetrics:
        """`GET /api/dev/workstations/{id}/metrics`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/metrics",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, DevWorkstationMetrics)


class DevWorkstationsMetricsWithRawResponse:
    """The methods of :class:`DevWorkstationsMetrics`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsMetrics) -> None:
        self.list_dev_workstation_metrics = to_raw_response_wrapper(
            resource.list_dev_workstation_metrics
        )
