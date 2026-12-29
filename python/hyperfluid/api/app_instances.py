# this file is @generated
"""App instances API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AppInstanceCustomDomain,
    AppInstanceResponse,
    CreateAppInstanceCrdRequestBody,
    PatchAppInstanceRequestBody,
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
    serialize_query_params,
)

if t.TYPE_CHECKING:
    from ..models import (
        AppInstanceCustomDomainParam,
    )


class AsyncAppInstances(ApiBaseAsync):
    """App instances API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAppInstancesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAppInstancesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        slug: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AppInstanceResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "slug": slug,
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
        return decode_response(response, list[AppInstanceResponse])

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        slug: str,
        template_name: str,
        template_version: str,
        custom_domains: t.Sequence[
            AppInstanceCustomDomain | AppInstanceCustomDomainParam
        ]
        | None = None,
        parameters: t.Any = None,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AppInstanceResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd`.

        :param custom_domains: Custom domains to attach at install time, each to the template's public ContainerApp (a `ContainerApp` component declaring `network.host`) it names. Optional, at most 8.
        :param parameters: Concrete parameter values. Keys must match `AppTemplate.spec.parameters[*].name`. Validation against the declared parameter schema happens in the platform.
        :param slug: DNS-1123 slug, also the initial display name (override later via `PATCH .../app-instances/{slug}`).
        :param tags: Tags on the installed app, under the platform tag rule. Absent stores none.
        :param template_name: Name of the `AppTemplate` to instantiate.
        :param template_version: Semver version declared in `AppTemplate.spec.metadata.version`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateAppInstanceCrdRequestBody(
                        custom_domains=custom_domains,
                        parameters=parameters,
                        slug=slug,
                        tags=tags,
                        template_name=template_name,
                        template_version=template_version,
                    ),
                    CreateAppInstanceCrdRequestBody,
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
        return decode_response(response, AppInstanceResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        slug: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AppInstanceResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "slug": slug,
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
        return decode_response(response, AppInstanceResponse)

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        slug: str,
        *,
        description: str | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AppInstanceResponse:
        """`PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}`.

        :param description: Optional free-text description. Pass `null` to clear an existing description.
        :param tags: Replacement tag list, under the platform tag rule: at most 20, none blank, each at most 64 bytes, none reserved for the platform. A tag already stored on the instance is accepted as it is. Pass an empty array to clear all tags."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "slug": slug,
                },
                json_body=to_json_value(
                    PatchAppInstanceRequestBody(
                        description=description,
                        tags=tags,
                    ),
                    PatchAppInstanceRequestBody,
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
        return decode_response(response, AppInstanceResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        slug: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "slug": slug,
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


class AsyncAppInstancesWithRawResponse:
    """The methods of :class:`AsyncAppInstances`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAppInstances) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)


class AppInstances(ApiBaseSync):
    """App instances API."""

    @property
    def with_raw_response(self) -> AppInstancesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AppInstancesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        slug: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AppInstanceResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "slug": slug,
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
        return decode_response(response, list[AppInstanceResponse])

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        slug: str,
        template_name: str,
        template_version: str,
        custom_domains: t.Sequence[
            AppInstanceCustomDomain | AppInstanceCustomDomainParam
        ]
        | None = None,
        parameters: t.Any = None,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AppInstanceResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd`.

        :param custom_domains: Custom domains to attach at install time, each to the template's public ContainerApp (a `ContainerApp` component declaring `network.host`) it names. Optional, at most 8.
        :param parameters: Concrete parameter values. Keys must match `AppTemplate.spec.parameters[*].name`. Validation against the declared parameter schema happens in the platform.
        :param slug: DNS-1123 slug, also the initial display name (override later via `PATCH .../app-instances/{slug}`).
        :param tags: Tags on the installed app, under the platform tag rule. Absent stores none.
        :param template_name: Name of the `AppTemplate` to instantiate.
        :param template_version: Semver version declared in `AppTemplate.spec.metadata.version`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateAppInstanceCrdRequestBody(
                        custom_domains=custom_domains,
                        parameters=parameters,
                        slug=slug,
                        tags=tags,
                        template_name=template_name,
                        template_version=template_version,
                    ),
                    CreateAppInstanceCrdRequestBody,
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
        return decode_response(response, AppInstanceResponse)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        slug: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AppInstanceResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "slug": slug,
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
        return decode_response(response, AppInstanceResponse)

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        slug: str,
        *,
        description: str | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AppInstanceResponse:
        """`PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}`.

        :param description: Optional free-text description. Pass `null` to clear an existing description.
        :param tags: Replacement tag list, under the platform tag rule: at most 20, none blank, each at most 64 bytes, none reserved for the platform. A tag already stored on the instance is accepted as it is. Pass an empty array to clear all tags."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "slug": slug,
                },
                json_body=to_json_value(
                    PatchAppInstanceRequestBody(
                        description=description,
                        tags=tags,
                    ),
                    PatchAppInstanceRequestBody,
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
        return decode_response(response, AppInstanceResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        slug: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/app-instances/{slug}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "slug": slug,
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


class AppInstancesWithRawResponse:
    """The methods of :class:`AppInstances`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AppInstances) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
