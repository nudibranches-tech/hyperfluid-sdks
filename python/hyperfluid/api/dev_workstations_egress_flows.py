# this file is @generated
"""Dev workstations egress flows API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DevWorkstationEgressFlowsResponse,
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
    serialize_query_params,
)


class AsyncDevWorkstationsEgressFlows(ApiBaseAsync):
    """Dev workstations egress flows API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsEgressFlowsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsEgressFlowsWithRawResponse(self)

    async def list_dev_workstation_egress_flows(
        self,
        id: UUID,
        *,
        since_secs: int | None = None,
        verdict: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DevWorkstationEgressFlowsResponse:
        """`GET /api/dev/workstations/{id}/egress/flows`.

        :param since_secs: Lookback window in seconds. Default 900 (15 min), clamped to [`MAX_SINCE_SECS`].
        :param verdict: `all` (default) | `forwarded` | `dropped`. Any other value is a 400."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/egress/flows",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "since_secs": since_secs,
                        "verdict": verdict,
                    },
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
        return decode_response(response, DevWorkstationEgressFlowsResponse)


class AsyncDevWorkstationsEgressFlowsWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsEgressFlows`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsEgressFlows) -> None:
        self.list_dev_workstation_egress_flows = async_to_raw_response_wrapper(
            resource.list_dev_workstation_egress_flows
        )


class DevWorkstationsEgressFlows(ApiBaseSync):
    """Dev workstations egress flows API."""

    @property
    def with_raw_response(self) -> DevWorkstationsEgressFlowsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsEgressFlowsWithRawResponse(self)

    def list_dev_workstation_egress_flows(
        self,
        id: UUID,
        *,
        since_secs: int | None = None,
        verdict: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DevWorkstationEgressFlowsResponse:
        """`GET /api/dev/workstations/{id}/egress/flows`.

        :param since_secs: Lookback window in seconds. Default 900 (15 min), clamped to [`MAX_SINCE_SECS`].
        :param verdict: `all` (default) | `forwarded` | `dropped`. Any other value is a 400."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/egress/flows",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "since_secs": since_secs,
                        "verdict": verdict,
                    },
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
        return decode_response(response, DevWorkstationEgressFlowsResponse)


class DevWorkstationsEgressFlowsWithRawResponse:
    """The methods of :class:`DevWorkstationsEgressFlows`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsEgressFlows) -> None:
        self.list_dev_workstation_egress_flows = to_raw_response_wrapper(
            resource.list_dev_workstation_egress_flows
        )
