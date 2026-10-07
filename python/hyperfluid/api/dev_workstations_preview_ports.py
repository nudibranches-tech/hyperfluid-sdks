# this file is @generated
"""Dev workstations preview ports API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    PreviewPortsResponse,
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


class AsyncDevWorkstationsPreviewPorts(ApiBaseAsync):
    """Dev workstations preview ports API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsPreviewPortsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsPreviewPortsWithRawResponse(self)

    async def list_dev_workstation_ports(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PreviewPortsResponse:
        """`GET /api/dev/workstations/{id}/ports`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/ports",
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
        return decode_response(response, PreviewPortsResponse)


class AsyncDevWorkstationsPreviewPortsWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsPreviewPorts`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsPreviewPorts) -> None:
        self.list_dev_workstation_ports = async_to_raw_response_wrapper(
            resource.list_dev_workstation_ports
        )


class DevWorkstationsPreviewPorts(ApiBaseSync):
    """Dev workstations preview ports API."""

    @property
    def with_raw_response(self) -> DevWorkstationsPreviewPortsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsPreviewPortsWithRawResponse(self)

    def list_dev_workstation_ports(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PreviewPortsResponse:
        """`GET /api/dev/workstations/{id}/ports`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/ports",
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
        return decode_response(response, PreviewPortsResponse)


class DevWorkstationsPreviewPortsWithRawResponse:
    """The methods of :class:`DevWorkstationsPreviewPorts`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsPreviewPorts) -> None:
        self.list_dev_workstation_ports = to_raw_response_wrapper(
            resource.list_dev_workstation_ports
        )
