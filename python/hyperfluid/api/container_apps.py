# this file is @generated
"""Container apps API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ContainerAppPlatformUrlResponse,
    ContainerAppResponse,
    CustomDomainAvailabilityResponse,
    ListExternalNetworksResponse,
    PatchContainerAppRequestBody,
    ResourceTierCatalogResponse,
    TestImagePullRequestBody,
    TestImagePullResponse,
    TestOciLoginRequestBody,
    TestOciLoginResponse,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncEventStream,
    EventStream,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)
from .container_apps_crd import (
    AsyncContainerAppsCrd,
    AsyncContainerAppsCrdWithRawResponse,
    ContainerAppsCrd,
    ContainerAppsCrdWithRawResponse,
)
from .container_apps_pods import (
    AsyncContainerAppsPods,
    AsyncContainerAppsPodsWithRawResponse,
    ContainerAppsPods,
    ContainerAppsPodsWithRawResponse,
)

if t.TYPE_CHECKING:
    pass


class AsyncContainerApps(ApiBaseAsync):
    """Container apps API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncContainerAppsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncContainerAppsWithRawResponse(self)

    @functools.cached_property
    def crd(self) -> AsyncContainerAppsCrd:
        """The crd API."""
        return AsyncContainerAppsCrd(self._cfg, self._httpx_client)

    @functools.cached_property
    def pods(self) -> AsyncContainerAppsPods:
        """The pods API."""
        return AsyncContainerAppsPods(self._cfg, self._httpx_client)

    async def list_caas_resource_tiers(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceTierCatalogResponse:
        """`GET /api/v1/caas/resource-tiers`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/caas/resource-tiers",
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
        return decode_response(response, ResourceTierCatalogResponse)

    async def test_oci_login(
        self,
        organization_id: UUID,
        *,
        password: str,
        registry_url: str,
        username: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TestOciLoginResponse:
        """`POST /api/v1/organizations/{organization_id}/container-apps/test-oci-login`.

        :param registry_url: Registry URL, e.g. `https://ghcr.io` or `registry.example.com:5000`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/container-apps/test-oci-login",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TestOciLoginRequestBody(
                        password=password,
                        registry_url=registry_url,
                        username=username,
                    ),
                    TestOciLoginRequestBody,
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
        return decode_response(response, TestOciLoginResponse)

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
    ) -> ContainerAppResponse:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}",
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
        return decode_response(response, ContainerAppResponse)

    async def update(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppResponse:
        """`PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}`.

        :param description: Optional free-text description, at most 1000 characters. Pass `null` (or a blank value) to clear an existing description.
        :param name: Human-readable display name. Must not be empty when provided; at most 255 characters.
        :param tags: Replacement tag list, under the platform tag rule: at most 20, none blank, each at most 64 bytes, none reserved for the platform. A tag already stored on the app is accepted as it is. Pass an empty array to clear all tags."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                json_body=to_json_value(
                    PatchContainerAppRequestBody(
                        description=description,
                        name=name,
                        tags=tags,
                    ),
                    PatchContainerAppRequestBody,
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
        return decode_response(response, ContainerAppResponse)

    async def list_logs(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncEventStream:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/logs`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                stream=True,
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
        return AsyncEventStream(response)

    async def check_custom_domain_availability(
        self,
        organization_id: UUID,
        *,
        fqdn: str,
        app_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomDomainAvailabilityResponse:
        """`GET /api/v1/organizations/{organization_id}/custom-domains/availability`.

        :param fqdn: FQDN to test, e.g. `app.acme.com`. Normalised server-side.
        :param app_id: Container app the FQDN would be assigned to. When set, that app's own claim on the FQDN is not reported as a conflict, so an edit dialog can re-submit unchanged domains."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/custom-domains/availability",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "fqdn": fqdn,
                        "app_id": app_id,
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
        return decode_response(response, CustomDomainAvailabilityResponse)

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
    ) -> builtins.list[ContainerAppResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps",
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
        return decode_response(response, list[ContainerAppResponse])

    async def retrieve_platform_url(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppPlatformUrlResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url`.

        :param name: The app name (slug) as it would be submitted on create."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url",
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
                        "name": name,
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
        return decode_response(response, ContainerAppPlatformUrlResponse)

    async def test_image_pull(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        image_repository: str,
        image_tag: str,
        image_pull_secret: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TestImagePullResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull`.

        :param image_pull_secret: Optional secret-manager entry name with OCI credentials. Omit for public images.
        :param image_repository: Image repository, e.g. `ghcr.io/my-org/my-app`.
        :param image_tag: Image tag, e.g. `1.2.3` or `latest`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TestImagePullRequestBody(
                        image_pull_secret=image_pull_secret,
                        image_repository=image_repository,
                        image_tag=image_tag,
                    ),
                    TestImagePullRequestBody,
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
        return decode_response(response, TestImagePullResponse)

    async def list_org_harbor_external_networks(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListExternalNetworksResponse:
        """`GET /api/v1/orgs/{organization_id}/harbors/{harbor_id}/external-networks`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/harbors/{harbor_id}/external-networks",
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
        return decode_response(response, ListExternalNetworksResponse)


class AsyncContainerAppsWithRawResponse:
    """The methods of :class:`AsyncContainerApps`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncContainerApps) -> None:
        self._resource = resource
        self.list_caas_resource_tiers = async_to_raw_response_wrapper(
            resource.list_caas_resource_tiers
        )
        self.test_oci_login = async_to_raw_response_wrapper(resource.test_oci_login)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)
        self.check_custom_domain_availability = async_to_raw_response_wrapper(
            resource.check_custom_domain_availability
        )
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve_platform_url = async_to_raw_response_wrapper(
            resource.retrieve_platform_url
        )
        self.test_image_pull = async_to_raw_response_wrapper(resource.test_image_pull)
        self.list_org_harbor_external_networks = async_to_raw_response_wrapper(
            resource.list_org_harbor_external_networks
        )

    @property
    def crd(self) -> AsyncContainerAppsCrdWithRawResponse:
        """The crd API."""
        return AsyncContainerAppsCrdWithRawResponse(self._resource.crd)

    @property
    def pods(self) -> AsyncContainerAppsPodsWithRawResponse:
        """The pods API."""
        return AsyncContainerAppsPodsWithRawResponse(self._resource.pods)


class ContainerApps(ApiBaseSync):
    """Container apps API."""

    @property
    def with_raw_response(self) -> ContainerAppsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ContainerAppsWithRawResponse(self)

    @functools.cached_property
    def crd(self) -> ContainerAppsCrd:
        """The crd API."""
        return ContainerAppsCrd(self._cfg, self._httpx_client)

    @functools.cached_property
    def pods(self) -> ContainerAppsPods:
        """The pods API."""
        return ContainerAppsPods(self._cfg, self._httpx_client)

    def list_caas_resource_tiers(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceTierCatalogResponse:
        """`GET /api/v1/caas/resource-tiers`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/caas/resource-tiers",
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
        return decode_response(response, ResourceTierCatalogResponse)

    def test_oci_login(
        self,
        organization_id: UUID,
        *,
        password: str,
        registry_url: str,
        username: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TestOciLoginResponse:
        """`POST /api/v1/organizations/{organization_id}/container-apps/test-oci-login`.

        :param registry_url: Registry URL, e.g. `https://ghcr.io` or `registry.example.com:5000`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/container-apps/test-oci-login",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TestOciLoginRequestBody(
                        password=password,
                        registry_url=registry_url,
                        username=username,
                    ),
                    TestOciLoginRequestBody,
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
        return decode_response(response, TestOciLoginResponse)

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
    ) -> ContainerAppResponse:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}",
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
        return decode_response(response, ContainerAppResponse)

    def update(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppResponse:
        """`PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}`.

        :param description: Optional free-text description, at most 1000 characters. Pass `null` (or a blank value) to clear an existing description.
        :param name: Human-readable display name. Must not be empty when provided; at most 255 characters.
        :param tags: Replacement tag list, under the platform tag rule: at most 20, none blank, each at most 64 bytes, none reserved for the platform. A tag already stored on the app is accepted as it is. Pass an empty array to clear all tags."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                json_body=to_json_value(
                    PatchContainerAppRequestBody(
                        description=description,
                        name=name,
                        tags=tags,
                    ),
                    PatchContainerAppRequestBody,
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
        return decode_response(response, ContainerAppResponse)

    def list_logs(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EventStream:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/logs`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                stream=True,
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
        return EventStream(response)

    def check_custom_domain_availability(
        self,
        organization_id: UUID,
        *,
        fqdn: str,
        app_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomDomainAvailabilityResponse:
        """`GET /api/v1/organizations/{organization_id}/custom-domains/availability`.

        :param fqdn: FQDN to test, e.g. `app.acme.com`. Normalised server-side.
        :param app_id: Container app the FQDN would be assigned to. When set, that app's own claim on the FQDN is not reported as a conflict, so an edit dialog can re-submit unchanged domains."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/custom-domains/availability",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "fqdn": fqdn,
                        "app_id": app_id,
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
        return decode_response(response, CustomDomainAvailabilityResponse)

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
    ) -> builtins.list[ContainerAppResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps",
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
        return decode_response(response, list[ContainerAppResponse])

    def retrieve_platform_url(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppPlatformUrlResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url`.

        :param name: The app name (slug) as it would be submitted on create."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/platform-url",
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
                        "name": name,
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
        return decode_response(response, ContainerAppPlatformUrlResponse)

    def test_image_pull(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        image_repository: str,
        image_tag: str,
        image_pull_secret: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TestImagePullResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull`.

        :param image_pull_secret: Optional secret-manager entry name with OCI credentials. Omit for public images.
        :param image_repository: Image repository, e.g. `ghcr.io/my-org/my-app`.
        :param image_tag: Image tag, e.g. `1.2.3` or `latest`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/test-image-pull",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TestImagePullRequestBody(
                        image_pull_secret=image_pull_secret,
                        image_repository=image_repository,
                        image_tag=image_tag,
                    ),
                    TestImagePullRequestBody,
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
        return decode_response(response, TestImagePullResponse)

    def list_org_harbor_external_networks(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListExternalNetworksResponse:
        """`GET /api/v1/orgs/{organization_id}/harbors/{harbor_id}/external-networks`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/harbors/{harbor_id}/external-networks",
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
        return decode_response(response, ListExternalNetworksResponse)


class ContainerAppsWithRawResponse:
    """The methods of :class:`ContainerApps`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ContainerApps) -> None:
        self._resource = resource
        self.list_caas_resource_tiers = to_raw_response_wrapper(
            resource.list_caas_resource_tiers
        )
        self.test_oci_login = to_raw_response_wrapper(resource.test_oci_login)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.list_logs = to_raw_response_wrapper(resource.list_logs)
        self.check_custom_domain_availability = to_raw_response_wrapper(
            resource.check_custom_domain_availability
        )
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve_platform_url = to_raw_response_wrapper(
            resource.retrieve_platform_url
        )
        self.test_image_pull = to_raw_response_wrapper(resource.test_image_pull)
        self.list_org_harbor_external_networks = to_raw_response_wrapper(
            resource.list_org_harbor_external_networks
        )

    @property
    def crd(self) -> ContainerAppsCrdWithRawResponse:
        """The crd API."""
        return ContainerAppsCrdWithRawResponse(self._resource.crd)

    @property
    def pods(self) -> ContainerAppsPodsWithRawResponse:
        """The pods API."""
        return ContainerAppsPodsWithRawResponse(self._resource.pods)
