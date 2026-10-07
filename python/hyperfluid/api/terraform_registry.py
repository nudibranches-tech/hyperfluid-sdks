# this file is @generated
"""Terraform registry API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    DiscoveryResponse,
    DownloadResponse,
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

    async def retrieve_terraform(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DiscoveryResponse:
        """`GET /.well-known/terraform.json`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/.well-known/terraform.json",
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
        return decode_response(response, DiscoveryResponse)

    async def download_artifact(
        self,
        version: str,
        filename: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`GET /downloads/terraform-provider/{version}/{filename}`."""
        await self._request(
            ApiRequest(
                method="get",
                path="/downloads/terraform-provider/{version}/{filename}",
                path_params={
                    "version": version,
                    "filename": filename,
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

    async def download(
        self,
        namespace: str,
        provider_type: str,
        version: str,
        os: str,
        arch: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DownloadResponse:
        """`GET /v1/providers/{namespace}/{provider_type}/{version}/download/{os}/{arch}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/v1/providers/{namespace}/{provider_type}/{version}/download/{os}/{arch}",
                path_params={
                    "namespace": namespace,
                    "provider_type": provider_type,
                    "version": version,
                    "os": os,
                    "arch": arch,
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
        return decode_response(response, DownloadResponse)


class AsyncTerraformRegistryWithRawResponse:
    """The methods of :class:`AsyncTerraformRegistry`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncTerraformRegistry) -> None:
        self.retrieve_terraform = async_to_raw_response_wrapper(
            resource.retrieve_terraform
        )
        self.download_artifact = async_to_raw_response_wrapper(
            resource.download_artifact
        )
        self.list_provider_versions = async_to_raw_response_wrapper(
            resource.list_provider_versions
        )
        self.download = async_to_raw_response_wrapper(resource.download)


class TerraformRegistry(ApiBaseSync):
    """Terraform registry API."""

    @property
    def with_raw_response(self) -> TerraformRegistryWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return TerraformRegistryWithRawResponse(self)

    def retrieve_terraform(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DiscoveryResponse:
        """`GET /.well-known/terraform.json`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/.well-known/terraform.json",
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
        return decode_response(response, DiscoveryResponse)

    def download_artifact(
        self,
        version: str,
        filename: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`GET /downloads/terraform-provider/{version}/{filename}`."""
        self._request(
            ApiRequest(
                method="get",
                path="/downloads/terraform-provider/{version}/{filename}",
                path_params={
                    "version": version,
                    "filename": filename,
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

    def download(
        self,
        namespace: str,
        provider_type: str,
        version: str,
        os: str,
        arch: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DownloadResponse:
        """`GET /v1/providers/{namespace}/{provider_type}/{version}/download/{os}/{arch}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/v1/providers/{namespace}/{provider_type}/{version}/download/{os}/{arch}",
                path_params={
                    "namespace": namespace,
                    "provider_type": provider_type,
                    "version": version,
                    "os": os,
                    "arch": arch,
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
        return decode_response(response, DownloadResponse)


class TerraformRegistryWithRawResponse:
    """The methods of :class:`TerraformRegistry`, returning an :class:`APIResponse`."""

    def __init__(self, resource: TerraformRegistry) -> None:
        self.retrieve_terraform = to_raw_response_wrapper(resource.retrieve_terraform)
        self.download_artifact = to_raw_response_wrapper(resource.download_artifact)
        self.list_provider_versions = to_raw_response_wrapper(
            resource.list_provider_versions
        )
        self.download = to_raw_response_wrapper(resource.download)
