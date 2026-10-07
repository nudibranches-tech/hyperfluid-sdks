# this file is @generated
"""Registry views API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CatalogResponse,
    GcStatusResponse,
    ImageScan,
    RegistryUsageResponse,
    TagsResponse,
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


class AsyncRegistryViews(ApiBaseAsync):
    """Registry views API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRegistryViewsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRegistryViewsWithRawResponse(self)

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

    async def delete_organization_harbor_registry_project_image(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        image: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a whole image: resolve every tag's digest and delete each manifest.
        Editor role. Idempotent in spirit — an image with no tags is a no-op `204`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
                    ),
                    "image": image,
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

    async def delete_organization_harbor_registry_project_image_manifest(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        image: str,
        digest: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a single manifest by digest. Every tag pointing at this digest is
        removed with it (registry v2 deletes by digest). Editor role."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/manifests/{digest}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
                    ),
                    "image": image,
                    "digest": digest,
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

    async def retrieve_organization_harbor_registry_project_image_scan(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        image: str,
        *,
        reference: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ImageScan:
        """Fetch the stored scan report for an image reference's digest. `404` when the
        caller has no org role or the digest has no recorded scan.

        :param reference: Tag or digest to scan. A `sha256:…` value is used directly; anything else is treated as a tag and resolved to its manifest digest. Defaults to `latest`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/scan",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
                    ),
                    "image": image,
                },
                query_params=serialize_query_params(
                    {
                        "reference": reference,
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
        return decode_response(response, ImageScan)

    async def scan_organization_harbor_registry_project_image(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        image: str,
        *,
        reference: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ImageScan:
        """Request a manual scan of an image reference. Records a `pending` row and
        creates a `RegistryScan` CR (operator → Trivy Job → report). Editor role.
        Idempotent: re-requesting the same digest resets the row to `pending` and the
        CR create is a no-op on the deterministic name.

        :param reference: Tag or digest to scan. A `sha256:…` value is used directly; anything else is treated as a tag and resolved to its manifest digest. Defaults to `latest`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/scan",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
                    ),
                    "image": image,
                },
                query_params=serialize_query_params(
                    {
                        "reference": reference,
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
        return decode_response(response, ImageScan)

    async def list_organization_harbor_registry_project_image_tags(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        image: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TagsResponse:
        """List tags for `<harbor>/<project>/<image>`, with each tag's manifest digest and
        best-effort size, **gated on the caller's Hyperfluid org role**.

        Any org member (viewer / editor / owner) can read tags for any project in
        the harbor's registry. A caller with no org role gets `404` (indistinguishable
        from "no such project" — no existence leak). This mirrors how caas / dbaas /
        buckets are gated — a single org-level role, no per-project membership table."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/tags",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
                    ),
                    "image": image,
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
        return decode_response(response, TagsResponse)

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
        self.delete_organization_harbor_registry_project_image = (
            async_to_raw_response_wrapper(
                resource.delete_organization_harbor_registry_project_image
            )
        )
        self.delete_organization_harbor_registry_project_image_manifest = (
            async_to_raw_response_wrapper(
                resource.delete_organization_harbor_registry_project_image_manifest
            )
        )
        self.retrieve_organization_harbor_registry_project_image_scan = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_harbor_registry_project_image_scan
            )
        )
        self.scan_organization_harbor_registry_project_image = (
            async_to_raw_response_wrapper(
                resource.scan_organization_harbor_registry_project_image
            )
        )
        self.list_organization_harbor_registry_project_image_tags = (
            async_to_raw_response_wrapper(
                resource.list_organization_harbor_registry_project_image_tags
            )
        )
        self.retrieve_organization_harbor_registry_usage = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_harbor_registry_usage
            )
        )


class RegistryViews(ApiBaseSync):
    """Registry views API."""

    @property
    def with_raw_response(self) -> RegistryViewsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RegistryViewsWithRawResponse(self)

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

    def delete_organization_harbor_registry_project_image(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        image: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a whole image: resolve every tag's digest and delete each manifest.
        Editor role. Idempotent in spirit — an image with no tags is a no-op `204`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
                    ),
                    "image": image,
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

    def delete_organization_harbor_registry_project_image_manifest(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        image: str,
        digest: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a single manifest by digest. Every tag pointing at this digest is
        removed with it (registry v2 deletes by digest). Editor role."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/manifests/{digest}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
                    ),
                    "image": image,
                    "digest": digest,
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

    def retrieve_organization_harbor_registry_project_image_scan(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        image: str,
        *,
        reference: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ImageScan:
        """Fetch the stored scan report for an image reference's digest. `404` when the
        caller has no org role or the digest has no recorded scan.

        :param reference: Tag or digest to scan. A `sha256:…` value is used directly; anything else is treated as a tag and resolved to its manifest digest. Defaults to `latest`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/scan",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
                    ),
                    "image": image,
                },
                query_params=serialize_query_params(
                    {
                        "reference": reference,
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
        return decode_response(response, ImageScan)

    def scan_organization_harbor_registry_project_image(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        image: str,
        *,
        reference: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ImageScan:
        """Request a manual scan of an image reference. Records a `pending` row and
        creates a `RegistryScan` CR (operator → Trivy Job → report). Editor role.
        Idempotent: re-requesting the same digest resets the row to `pending` and the
        CR create is a no-op on the deterministic name.

        :param reference: Tag or digest to scan. A `sha256:…` value is used directly; anything else is treated as a tag and resolved to its manifest digest. Defaults to `latest`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/scan",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
                    ),
                    "image": image,
                },
                query_params=serialize_query_params(
                    {
                        "reference": reference,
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
        return decode_response(response, ImageScan)

    def list_organization_harbor_registry_project_image_tags(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        image: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TagsResponse:
        """List tags for `<harbor>/<project>/<image>`, with each tag's manifest digest and
        best-effort size, **gated on the caller's Hyperfluid org role**.

        Any org member (viewer / editor / owner) can read tags for any project in
        the harbor's registry. A caller with no org role gets `404` (indistinguishable
        from "no such project" — no existence leak). This mirrors how caas / dbaas /
        buckets are gated — a single org-level role, no per-project membership table."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/tags",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
                    ),
                    "image": image,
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
        return decode_response(response, TagsResponse)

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
        self.retrieve_organization_harbor_registry_catalog = to_raw_response_wrapper(
            resource.retrieve_organization_harbor_registry_catalog
        )
        self.retrieve_organization_harbor_registry = to_raw_response_wrapper(
            resource.retrieve_organization_harbor_registry
        )
        self.registry_organization_harbor = to_raw_response_wrapper(
            resource.registry_organization_harbor
        )
        self.delete_organization_harbor_registry_project_image = (
            to_raw_response_wrapper(
                resource.delete_organization_harbor_registry_project_image
            )
        )
        self.delete_organization_harbor_registry_project_image_manifest = (
            to_raw_response_wrapper(
                resource.delete_organization_harbor_registry_project_image_manifest
            )
        )
        self.retrieve_organization_harbor_registry_project_image_scan = (
            to_raw_response_wrapper(
                resource.retrieve_organization_harbor_registry_project_image_scan
            )
        )
        self.scan_organization_harbor_registry_project_image = to_raw_response_wrapper(
            resource.scan_organization_harbor_registry_project_image
        )
        self.list_organization_harbor_registry_project_image_tags = (
            to_raw_response_wrapper(
                resource.list_organization_harbor_registry_project_image_tags
            )
        )
        self.retrieve_organization_harbor_registry_usage = to_raw_response_wrapper(
            resource.retrieve_organization_harbor_registry_usage
        )
