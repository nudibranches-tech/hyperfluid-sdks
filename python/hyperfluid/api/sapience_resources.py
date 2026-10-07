# this file is @generated
"""Sapience resources API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    GpuResourcesResponse,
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


class AsyncSapienceResources(ApiBaseAsync):
    """Sapience resources API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSapienceResourcesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSapienceResourcesWithRawResponse(self)

    async def list_organization_sapience_gpu_resources(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GpuResourcesResponse:
        """`GET /api/v1/organizations/{organization_id}/sapience/gpu-resources`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/gpu-resources",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, GpuResourcesResponse)


class AsyncSapienceResourcesWithRawResponse:
    """The methods of :class:`AsyncSapienceResources`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSapienceResources) -> None:
        self.list_organization_sapience_gpu_resources = async_to_raw_response_wrapper(
            resource.list_organization_sapience_gpu_resources
        )


class SapienceResources(ApiBaseSync):
    """Sapience resources API."""

    @property
    def with_raw_response(self) -> SapienceResourcesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SapienceResourcesWithRawResponse(self)

    def list_organization_sapience_gpu_resources(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GpuResourcesResponse:
        """`GET /api/v1/organizations/{organization_id}/sapience/gpu-resources`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/gpu-resources",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, GpuResourcesResponse)


class SapienceResourcesWithRawResponse:
    """The methods of :class:`SapienceResources`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SapienceResources) -> None:
        self.list_organization_sapience_gpu_resources = to_raw_response_wrapper(
            resource.list_organization_sapience_gpu_resources
        )
