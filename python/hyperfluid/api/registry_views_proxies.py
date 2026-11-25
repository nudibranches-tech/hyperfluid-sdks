# this file is @generated
"""Registry views proxies API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateRegistryProxyRequestBody,
    MirrorBody,
    RegistryProxiesResponse,
    RegistryProxyImagesResponse,
    RegistryProxyResponse,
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
        MirrorBodyParam,
    )


class AsyncRegistryViewsProxies(ApiBaseAsync):
    """Registry views proxies API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRegistryViewsProxiesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRegistryViewsProxiesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryProxiesResponse:
        """List the harbor's registry proxies with their state. Member role."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, RegistryProxiesResponse)

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        remote_url: str,
        credentials_secret: str | None | Unset = UNSET,
        mirror: MirrorBody | MirrorBodyParam | None | Unset = UNSET,
        outbound_no_proxy: str | None | Unset = UNSET,
        outbound_proxy_url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryProxyResponse:
        """Declare a registry proxy: writes the `RegistryProxy` CR, which the operator
        reconciles. Editor role.

        :param credentials_secret: Name of a secret of the organization's secret manager holding the upstream credentials: a `json` secret `{"username": …, "password": …}`. The caller must be allowed to read it, and the upstream must be `https://`. Absent: anonymous pulls.
        :param name: Slug of the upstream within this registry (`dockerhub`, `ghcr`): the proxy is served under `…/proxy-<name>/`. Lowercase DNS label, at most 32 characters, immutable.
        :param outbound_proxy_url: The site's outbound HTTP proxy, `http(s)://host:port`, no credentials.
        :param remote_url: `https://` URL of the upstream registry API (`https://registry-1.docker.io`)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateRegistryProxyRequestBody(
                        credentials_secret=credentials_secret,
                        mirror=mirror,
                        name=name,
                        outbound_no_proxy=outbound_no_proxy,
                        outbound_proxy_url=outbound_proxy_url,
                        remote_url=remote_url,
                    ),
                    CreateRegistryProxyRequestBody,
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
        return decode_response(response, RegistryProxyResponse)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        upstream: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Remove a registry proxy: deletes the CR, the operator's children go with it.
        What it cached is no longer reachable: its tags leave the admission index,
        the traceability record stays until the registry is deleted. Editor role."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "upstream": upstream,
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

    async def list_images(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        upstream: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryProxyImagesResponse:
        """The images a proxy cached, most recently synced first, with their upstream
        reference, digest, sync times and scan state. Member role."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}/images",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "upstream": upstream,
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
        return decode_response(response, RegistryProxyImagesResponse)


class AsyncRegistryViewsProxiesWithRawResponse:
    """The methods of :class:`AsyncRegistryViewsProxies`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRegistryViewsProxies) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.list_images = async_to_raw_response_wrapper(resource.list_images)


class RegistryViewsProxies(ApiBaseSync):
    """Registry views proxies API."""

    @property
    def with_raw_response(self) -> RegistryViewsProxiesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RegistryViewsProxiesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryProxiesResponse:
        """List the harbor's registry proxies with their state. Member role."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, RegistryProxiesResponse)

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        remote_url: str,
        credentials_secret: str | None | Unset = UNSET,
        mirror: MirrorBody | MirrorBodyParam | None | Unset = UNSET,
        outbound_no_proxy: str | None | Unset = UNSET,
        outbound_proxy_url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryProxyResponse:
        """Declare a registry proxy: writes the `RegistryProxy` CR, which the operator
        reconciles. Editor role.

        :param credentials_secret: Name of a secret of the organization's secret manager holding the upstream credentials: a `json` secret `{"username": …, "password": …}`. The caller must be allowed to read it, and the upstream must be `https://`. Absent: anonymous pulls.
        :param name: Slug of the upstream within this registry (`dockerhub`, `ghcr`): the proxy is served under `…/proxy-<name>/`. Lowercase DNS label, at most 32 characters, immutable.
        :param outbound_proxy_url: The site's outbound HTTP proxy, `http(s)://host:port`, no credentials.
        :param remote_url: `https://` URL of the upstream registry API (`https://registry-1.docker.io`)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateRegistryProxyRequestBody(
                        credentials_secret=credentials_secret,
                        mirror=mirror,
                        name=name,
                        outbound_no_proxy=outbound_no_proxy,
                        outbound_proxy_url=outbound_proxy_url,
                        remote_url=remote_url,
                    ),
                    CreateRegistryProxyRequestBody,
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
        return decode_response(response, RegistryProxyResponse)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        upstream: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Remove a registry proxy: deletes the CR, the operator's children go with it.
        What it cached is no longer reachable: its tags leave the admission index,
        the traceability record stays until the registry is deleted. Editor role."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "upstream": upstream,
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

    def list_images(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        upstream: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryProxyImagesResponse:
        """The images a proxy cached, most recently synced first, with their upstream
        reference, digest, sync times and scan state. Member role."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}/images",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "upstream": upstream,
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
        return decode_response(response, RegistryProxyImagesResponse)


class RegistryViewsProxiesWithRawResponse:
    """The methods of :class:`RegistryViewsProxies`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RegistryViewsProxies) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.list_images = to_raw_response_wrapper(resource.list_images)
