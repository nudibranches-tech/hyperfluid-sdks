# this file is @generated
"""Registry views API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CatalogResponse,
    GcStatusResponse,
    RegistryUsageResponse,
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
from .registry_views_projects import (
    AsyncRegistryViewsProjects,
    AsyncRegistryViewsProjectsWithRawResponse,
    RegistryViewsProjects,
    RegistryViewsProjectsWithRawResponse,
)
from .registry_views_proxies import (
    AsyncRegistryViewsProxies,
    AsyncRegistryViewsProxiesWithRawResponse,
    RegistryViewsProxies,
    RegistryViewsProxiesWithRawResponse,
)


class AsyncRegistryViews(ApiBaseAsync):
    """Registry views API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRegistryViewsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRegistryViewsWithRawResponse(self)

    @functools.cached_property
    def projects(self) -> AsyncRegistryViewsProjects:
        """The projects API."""
        return AsyncRegistryViewsProjects(self._cfg, self._httpx_client)

    @functools.cached_property
    def proxies(self) -> AsyncRegistryViewsProxies:
        """The proxies API."""
        return AsyncRegistryViewsProxies(self._cfg, self._httpx_client)

    async def retrieve_organization_harbor_registry_catalog(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogResponse:
        """List the repositories under the harbor's registry, **filtered by the caller's
        Hyperfluid org role**.

        Any org member (viewer / editor / owner) can see ALL projects in the org's
        registry (access is now determined solely by org role, not per-project
        membership). A caller with no org role sees an empty list. This mirrors how
        caas / dbaas / buckets are gated — a single org-level role, no per-project
        membership table."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/catalog",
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
        return decode_response(response, CatalogResponse)

    async def retrieve_organization_harbor_registry(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GcStatusResponse:
        """Get the GC schedule and last-run status for the harbor's registry. Reads
        the Registry CR directly (no DB). Member role."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/gc",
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
        return decode_response(response, GcStatusResponse)

    async def registry_organization_harbor(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Trigger a manual GC run on the harbor's registry. Patches the Registry CR
        annotation `hyperfluid.nudibranches.tech/gc-requested-at` to the current
        RFC3339 time; the operator reconciler creates a one-shot Job. Editor role."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/gc",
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

    async def retrieve_organization_harbor_registry_usage(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryUsageResponse:
        """The usage / quota read view for the harbor's registry.

        Any org member (viewer / editor / owner) can see all project usage. A caller
        with no org role receives an empty usage response. This mirrors how caas /
        dbaas / buckets are gated — a single org-level role, no per-project
        membership table."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/usage",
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
        return decode_response(response, RegistryUsageResponse)


class AsyncRegistryViewsWithRawResponse:
    """The methods of :class:`AsyncRegistryViews`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRegistryViews) -> None:
        self._resource = resource
        self.retrieve_organization_harbor_registry_catalog = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_harbor_registry_catalog
            )
        )
        self.retrieve_organization_harbor_registry = async_to_raw_response_wrapper(
            resource.retrieve_organization_harbor_registry
        )
        self.registry_organization_harbor = async_to_raw_response_wrapper(
            resource.registry_organization_harbor
        )
        self.retrieve_organization_harbor_registry_usage = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_harbor_registry_usage
            )
        )

    @property
    def projects(self) -> AsyncRegistryViewsProjectsWithRawResponse:
        """The projects API."""
        return AsyncRegistryViewsProjectsWithRawResponse(self._resource.projects)

    @property
    def proxies(self) -> AsyncRegistryViewsProxiesWithRawResponse:
        """The proxies API."""
        return AsyncRegistryViewsProxiesWithRawResponse(self._resource.proxies)


class RegistryViews(ApiBaseSync):
    """Registry views API."""

    @property
    def with_raw_response(self) -> RegistryViewsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RegistryViewsWithRawResponse(self)

    @functools.cached_property
    def projects(self) -> RegistryViewsProjects:
        """The projects API."""
        return RegistryViewsProjects(self._cfg, self._httpx_client)

    @functools.cached_property
    def proxies(self) -> RegistryViewsProxies:
        """The proxies API."""
        return RegistryViewsProxies(self._cfg, self._httpx_client)

    def retrieve_organization_harbor_registry_catalog(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogResponse:
        """List the repositories under the harbor's registry, **filtered by the caller's
        Hyperfluid org role**.

        Any org member (viewer / editor / owner) can see ALL projects in the org's
        registry (access is now determined solely by org role, not per-project
        membership). A caller with no org role sees an empty list. This mirrors how
        caas / dbaas / buckets are gated — a single org-level role, no per-project
        membership table."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/catalog",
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
        return decode_response(response, CatalogResponse)

    def retrieve_organization_harbor_registry(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GcStatusResponse:
        """Get the GC schedule and last-run status for the harbor's registry. Reads
        the Registry CR directly (no DB). Member role."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/gc",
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
        return decode_response(response, GcStatusResponse)

    def registry_organization_harbor(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Trigger a manual GC run on the harbor's registry. Patches the Registry CR
        annotation `hyperfluid.nudibranches.tech/gc-requested-at` to the current
        RFC3339 time; the operator reconciler creates a one-shot Job. Editor role."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/gc",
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

    def retrieve_organization_harbor_registry_usage(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryUsageResponse:
        """The usage / quota read view for the harbor's registry.

        Any org member (viewer / editor / owner) can see all project usage. A caller
        with no org role receives an empty usage response. This mirrors how caas /
        dbaas / buckets are gated — a single org-level role, no per-project
        membership table."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/usage",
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
        return decode_response(response, RegistryUsageResponse)


class RegistryViewsWithRawResponse:
    """The methods of :class:`RegistryViews`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RegistryViews) -> None:
        self._resource = resource
        self.retrieve_organization_harbor_registry_catalog = to_raw_response_wrapper(
            resource.retrieve_organization_harbor_registry_catalog
        )
        self.retrieve_organization_harbor_registry = to_raw_response_wrapper(
            resource.retrieve_organization_harbor_registry
        )
        self.registry_organization_harbor = to_raw_response_wrapper(
            resource.registry_organization_harbor
        )
        self.retrieve_organization_harbor_registry_usage = to_raw_response_wrapper(
            resource.retrieve_organization_harbor_registry_usage
        )

    @property
    def projects(self) -> RegistryViewsProjectsWithRawResponse:
        """The projects API."""
        return RegistryViewsProjectsWithRawResponse(self._resource.projects)

    @property
    def proxies(self) -> RegistryViewsProxiesWithRawResponse:
        """The proxies API."""
        return RegistryViewsProxiesWithRawResponse(self._resource.proxies)
