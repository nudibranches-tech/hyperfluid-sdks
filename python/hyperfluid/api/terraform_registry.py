# this file is @generated
"""Terraform registry API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    VersionsResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)


class AsyncTerraformRegistry(ApiBaseAsync):
    """Terraform registry API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncTerraformRegistryWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncTerraformRegistryWithRawResponse(self)

    async def list_provider_versions(
        self,
        namespace: str,
        provider_type: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VersionsResponse:
        """`GET /v1/providers/{namespace}/{provider_type}/versions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/v1/providers/{namespace}/{provider_type}/versions",
                path_params={
                    "namespace": namespace,
                    "provider_type": provider_type,
                },
                security=[],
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
        return decode_response(response, VersionsResponse)


class AsyncTerraformRegistryWithRawResponse:
    """The methods of :class:`AsyncTerraformRegistry`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncTerraformRegistry) -> None:
        self.list_provider_versions = async_to_raw_response_wrapper(
            resource.list_provider_versions
        )


class TerraformRegistry(ApiBaseSync):
    """Terraform registry API."""

    @property
    def with_raw_response(self) -> TerraformRegistryWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return TerraformRegistryWithRawResponse(self)

    def list_provider_versions(
        self,
        namespace: str,
        provider_type: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VersionsResponse:
        """`GET /v1/providers/{namespace}/{provider_type}/versions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/v1/providers/{namespace}/{provider_type}/versions",
                path_params={
                    "namespace": namespace,
                    "provider_type": provider_type,
                },
                security=[],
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
        return decode_response(response, VersionsResponse)


class TerraformRegistryWithRawResponse:
    """The methods of :class:`TerraformRegistry`, returning an :class:`APIResponse`."""

    def __init__(self, resource: TerraformRegistry) -> None:
        self.list_provider_versions = to_raw_response_wrapper(
            resource.list_provider_versions
        )
