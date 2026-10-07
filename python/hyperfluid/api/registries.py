# this file is @generated
"""Registries API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    RegistryResponse,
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


class AsyncRegistries(ApiBaseAsync):
    """Registries API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRegistriesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRegistriesWithRawResponse(self)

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
    ) -> builtins.list[RegistryResponse]:
        """List the harbor's registries (zero or one in v1 — one-per-harbor). Reads
        from the console DB; status fields (`is_ready`, `external_endpoint`) are
        operator-synced via the internal `update_registry_status` endpoint."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries",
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
        return decode_response(response, list[RegistryResponse])

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryResponse:
        """Create the harbor's single `Registry` CR and block on the CR↔DB bridge.

        Lifecycle (mirrors `container_apps/create_crd.rs`):
        1. resolve the org → slug (for the CR namespace `hf-<org-slug>`),
        2. resolve the harbor → slug (for the CR name `<harbor-slug>-registry`),
        3. validate the harbor belongs to the org,
        4. validate the harbor slug / resulting CR name fits RFC1123 63 chars,
        5. if the harbor already has a registry row, return it (one-per-harbor, idempotent),
        6. build the `Registry` CR spec — `registry_base_domain` is templated from
           the console's configured ingress base domain (`registry_base_domain`
           config, falling back to `console_base_domain`), **never hardcoded**;
           `bucket_prefix` uses the CRD's `registry/` default,
        7. create the CR (the console never touches K8s infra — the operator
           reconciles it),
        8. `wait_for_registry_id` until the reconciler stamps the DB-row id; on
           timeout, DELETE the CR so we don't leave an orphan,
        9. fetch the row from the DB and return it."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries/crd",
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
        return decode_response(response, RegistryResponse)

    async def delete_crd(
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
        """Delete the harbor's `Registry` CR. The operator's finalizer cascades the
        in-namespace children (Deployment/Service/route/ConfigMaps/creds Secret) and
        `registries` row CASCADEs away with the harbor-scoped FK; the harbor's Ceph
        RGW tenant + data are intentionally retained (the tenant outlives the registry)."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries/crd",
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

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryResponse:
        """Get the harbor's single registry. Reads from the console DB; status fields
        (`is_ready`, `external_endpoint`) are operator-synced via the internal
        `update_registry_status` endpoint."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry",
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
        return decode_response(response, RegistryResponse)


class AsyncRegistriesWithRawResponse:
    """The methods of :class:`AsyncRegistries`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRegistries) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)


class Registries(ApiBaseSync):
    """Registries API."""

    @property
    def with_raw_response(self) -> RegistriesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RegistriesWithRawResponse(self)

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
    ) -> builtins.list[RegistryResponse]:
        """List the harbor's registries (zero or one in v1 — one-per-harbor). Reads
        from the console DB; status fields (`is_ready`, `external_endpoint`) are
        operator-synced via the internal `update_registry_status` endpoint."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries",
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
        return decode_response(response, list[RegistryResponse])

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryResponse:
        """Create the harbor's single `Registry` CR and block on the CR↔DB bridge.

        Lifecycle (mirrors `container_apps/create_crd.rs`):
        1. resolve the org → slug (for the CR namespace `hf-<org-slug>`),
        2. resolve the harbor → slug (for the CR name `<harbor-slug>-registry`),
        3. validate the harbor belongs to the org,
        4. validate the harbor slug / resulting CR name fits RFC1123 63 chars,
        5. if the harbor already has a registry row, return it (one-per-harbor, idempotent),
        6. build the `Registry` CR spec — `registry_base_domain` is templated from
           the console's configured ingress base domain (`registry_base_domain`
           config, falling back to `console_base_domain`), **never hardcoded**;
           `bucket_prefix` uses the CRD's `registry/` default,
        7. create the CR (the console never touches K8s infra — the operator
           reconciles it),
        8. `wait_for_registry_id` until the reconciler stamps the DB-row id; on
           timeout, DELETE the CR so we don't leave an orphan,
        9. fetch the row from the DB and return it."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries/crd",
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
        return decode_response(response, RegistryResponse)

    def delete_crd(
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
        """Delete the harbor's `Registry` CR. The operator's finalizer cascades the
        in-namespace children (Deployment/Service/route/ConfigMaps/creds Secret) and
        `registries` row CASCADEs away with the harbor-scoped FK; the harbor's Ceph
        RGW tenant + data are intentionally retained (the tenant outlives the registry)."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries/crd",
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

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryResponse:
        """Get the harbor's single registry. Reads from the console DB; status fields
        (`is_ready`, `external_endpoint`) are operator-synced via the internal
        `update_registry_status` endpoint."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry",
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
        return decode_response(response, RegistryResponse)


class RegistriesWithRawResponse:
    """The methods of :class:`Registries`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Registries) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
