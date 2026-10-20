# this file is @generated
"""Registry views projects images API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ImageScan,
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


class AsyncRegistryViewsProjectsImages(ApiBaseAsync):
    """Registry views projects images API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRegistryViewsProjectsImagesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRegistryViewsProjectsImagesWithRawResponse(self)

    async def delete(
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

    async def delete_manifest(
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

    async def retrieve_scan(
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

    async def scan(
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

    async def list_tags(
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


class AsyncRegistryViewsProjectsImagesWithRawResponse:
    """The methods of :class:`AsyncRegistryViewsProjectsImages`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRegistryViewsProjectsImages) -> None:
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.delete_manifest = async_to_raw_response_wrapper(resource.delete_manifest)
        self.retrieve_scan = async_to_raw_response_wrapper(resource.retrieve_scan)
        self.scan = async_to_raw_response_wrapper(resource.scan)
        self.list_tags = async_to_raw_response_wrapper(resource.list_tags)


class RegistryViewsProjectsImages(ApiBaseSync):
    """Registry views projects images API."""

    @property
    def with_raw_response(self) -> RegistryViewsProjectsImagesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RegistryViewsProjectsImagesWithRawResponse(self)

    def delete(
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

    def delete_manifest(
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

    def retrieve_scan(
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

    def scan(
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

    def list_tags(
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


class RegistryViewsProjectsImagesWithRawResponse:
    """The methods of :class:`RegistryViewsProjectsImages`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RegistryViewsProjectsImages) -> None:
        self.delete = to_raw_response_wrapper(resource.delete)
        self.delete_manifest = to_raw_response_wrapper(resource.delete_manifest)
        self.retrieve_scan = to_raw_response_wrapper(resource.retrieve_scan)
        self.scan = to_raw_response_wrapper(resource.scan)
        self.list_tags = to_raw_response_wrapper(resource.list_tags)
