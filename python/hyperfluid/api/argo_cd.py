# this file is @generated
"""Argo cd API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ContainerAppArgocdResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .argo_cd_applications import (
    ArgoCdApplications,
    ArgoCdApplicationsWithRawResponse,
    AsyncArgoCdApplications,
    AsyncArgoCdApplicationsWithRawResponse,
)
from .argo_cd_connection import (
    ArgoCdConnection,
    ArgoCdConnectionWithRawResponse,
    AsyncArgoCdConnection,
    AsyncArgoCdConnectionWithRawResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)


class AsyncArgoCd(ApiBaseAsync):
    """Argo cd API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncArgoCdWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncArgoCdWithRawResponse(self)

    @functools.cached_property
    def applications(self) -> AsyncArgoCdApplications:
        """The applications API."""
        return AsyncArgoCdApplications(self._cfg, self._httpx_client)

    @functools.cached_property
    def connection(self) -> AsyncArgoCdConnection:
        """The connection API."""
        return AsyncArgoCdConnection(self._cfg, self._httpx_client)

    async def retrieve(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppArgocdResponse:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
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
        return decode_response(response, ContainerAppArgocdResponse)


class AsyncArgoCdWithRawResponse:
    """The methods of :class:`AsyncArgoCd`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncArgoCd) -> None:
        self._resource = resource
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)

    @property
    def applications(self) -> AsyncArgoCdApplicationsWithRawResponse:
        """The applications API."""
        return AsyncArgoCdApplicationsWithRawResponse(self._resource.applications)

    @property
    def connection(self) -> AsyncArgoCdConnectionWithRawResponse:
        """The connection API."""
        return AsyncArgoCdConnectionWithRawResponse(self._resource.connection)


class ArgoCd(ApiBaseSync):
    """Argo cd API."""

    @property
    def with_raw_response(self) -> ArgoCdWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ArgoCdWithRawResponse(self)

    @functools.cached_property
    def applications(self) -> ArgoCdApplications:
        """The applications API."""
        return ArgoCdApplications(self._cfg, self._httpx_client)

    @functools.cached_property
    def connection(self) -> ArgoCdConnection:
        """The connection API."""
        return ArgoCdConnection(self._cfg, self._httpx_client)

    def retrieve(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppArgocdResponse:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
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
        return decode_response(response, ContainerAppArgocdResponse)


class ArgoCdWithRawResponse:
    """The methods of :class:`ArgoCd`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ArgoCd) -> None:
        self._resource = resource
        self.retrieve = to_raw_response_wrapper(resource.retrieve)

    @property
    def applications(self) -> ArgoCdApplicationsWithRawResponse:
        """The applications API."""
        return ArgoCdApplicationsWithRawResponse(self._resource.applications)

    @property
    def connection(self) -> ArgoCdConnectionWithRawResponse:
        """The connection API."""
        return ArgoCdConnectionWithRawResponse(self._resource.connection)
