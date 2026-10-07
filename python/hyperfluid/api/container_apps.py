# this file is @generated
"""Container apps API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ContainerAppCrdSpecResponse,
    ContainerAppMetrics,
    ContainerAppPlatformUrlResponse,
    ContainerAppPodInfo,
    ContainerAppPortInput,
    ContainerAppResponse,
    CreateContainerAppCrdRequestBody,
    CustomDomainAvailabilityResponse,
    CustomDomainInput,
    CustomResourceInput,
    EnvVarInput,
    FileMountInput,
    PatchContainerAppCrdRequestBody,
    PatchContainerAppRequestBody,
    PersistenceInput,
    ResourceMode,
    ResourceModeLiteral,
    ResourceTier,
    ResourceTierCatalogResponse,
    ResourceTierLiteral,
    SecretRefInput,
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


class AsyncContainerApps(ApiBaseAsync):
    """Container apps API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncContainerAppsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncContainerAppsWithRawResponse(self)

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

        :param description: Optional free-text description. Pass `null` to clear an existing description.
        :param name: Human-readable display name. Must not be empty when provided.
        :param tags: Replacement tag list. Pass an empty array to clear all tags."""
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

    async def retrieve_crd(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd",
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
        return decode_response(response, ContainerAppCrdSpecResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd",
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

    async def update_crd(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        clear_health_check: bool | None | Unset = UNSET,
        clear_metrics: bool | None | Unset = UNSET,
        custom_domains: builtins.list[CustomDomainInput] | None | Unset = UNSET,
        custom_resources: CustomResourceInput | None | Unset = UNSET,
        enabled: bool | None | Unset = UNSET,
        env: builtins.list[EnvVarInput] | None | Unset = UNSET,
        expose_to_internet: bool | None | Unset = UNSET,
        file_mounts: builtins.list[FileMountInput] | None | Unset = UNSET,
        health_check_path: str | None | Unset = UNSET,
        health_check_port: int | None | Unset = UNSET,
        image_pull_secrets: builtins.list[str] | None | Unset = UNSET,
        image_repository: str | None | Unset = UNSET,
        image_tag: str | None | Unset = UNSET,
        metrics: ContainerAppMetrics | None | Unset = UNSET,
        persistence: builtins.list[PersistenceInput] | None | Unset = UNSET,
        port: int | None | Unset = UNSET,
        ports: builtins.list[ContainerAppPortInput] | None | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        resource_mode: ResourceMode | ResourceModeLiteral | None | Unset = UNSET,
        resource_tier: ResourceTier | ResourceTierLiteral | None | Unset = UNSET,
        resource_version: str | None | Unset = UNSET,
        secret_refs: builtins.list[SecretRefInput] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`.

        :param clear_health_check: When `true`, removes any existing health check from the spec. Mutually exclusive with `health_check_path` / `health_check_port`: sending both returns a 400 Bad Request.
        :param clear_metrics: When `true`, removes the metrics declaration. Mutually exclusive with `metrics`.
        :param custom_domains: Custom domains to expose the app on. PATCH semantics: `null` (omit) leaves existing entries alone; an empty array clears them; a non-empty array replaces the full list.
        :param enabled: Stop (`false`) or start (`true`) the application. `false` scales the workload to zero while keeping `replicas` in the spec; `true` runs that count again. Starting an app whose `replicas` is 0 (scaled down by hand) restores one replica unless `replicas` is set in the same call. Omit to leave the current value unchanged.
        :param expose_to_internet: When set, flips internet exposure on or off. `false` removes the platform host route and all custom-domain routes while keeping the ClusterIP Service. `true` restores them. Omit to leave the current value unchanged.
        :param file_mounts: Files to mount into the container. PATCH semantics: `null` (omit) leaves existing entries alone; an empty array clears them; a non-empty array replaces the full list. Subject to the same per-file and total inline size caps as `POST`.
        :param image_pull_secrets: Names of secrets from the secret store to use as image pull secrets. Replaces existing pull secrets when set.
        :param persistence: Persistent volumes attached to the container. PATCH semantics: `null` (omit) leaves existing entries alone; an empty array removes every entry from the spec; a non-empty array replaces the full list.  Note: removing an entry does NOT delete the underlying PVC. The operator surfaces `PersistenceReady=False` (`OrphanPersistenceVolumes`) listing the now-unreferenced PVCs and leaves them intact so data is never lost by accident. The only way to release the volumes is to delete the `ContainerApp` itself, at which point owner-reference GC releases the underlying PVs per the StorageClass `reclaimPolicy`.  `size` and `storageClass` are immutable per entry — the operator surfaces `PersistenceReady=False` (`ImmutablePersistenceChanged`) and refuses to apply the workload until the change is reverted. Adding or removing entries is allowed (subject to the orphan behavior above).
        :param port: **Deprecated — use `ports`.** Ignored by the operator once the spec carries a non-empty `ports`.
        :param ports: Ports the container listens on. PATCH semantics: `null` (omit) leaves existing entries alone; an empty array clears them, falling back to the deprecated single `port`; a non-empty array replaces the full list.
        :param resource_version: If set, the patch will be rejected with 409 Conflict when the live object's resourceVersion differs. Recommended for any UI-driven edit to prevent silent last-write-wins on concurrent modifications."""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                json_body=to_json_value(
                    PatchContainerAppCrdRequestBody(
                        clear_health_check=clear_health_check,
                        clear_metrics=clear_metrics,
                        custom_domains=custom_domains,
                        custom_resources=custom_resources,
                        enabled=enabled,
                        env=env,
                        expose_to_internet=expose_to_internet,
                        file_mounts=file_mounts,
                        health_check_path=health_check_path,
                        health_check_port=health_check_port,
                        image_pull_secrets=image_pull_secrets,
                        image_repository=image_repository,
                        image_tag=image_tag,
                        metrics=metrics,
                        persistence=persistence,
                        port=port,
                        ports=ports,
                        replicas=replicas,
                        resource_mode=t.cast(
                            "ResourceMode | None | Unset", resource_mode
                        ),
                        resource_tier=t.cast(
                            "ResourceTier | None | Unset", resource_tier
                        ),
                        resource_version=resource_version,
                        secret_refs=secret_refs,
                    ),
                    PatchContainerAppCrdRequestBody,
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

    async def crd_restart(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart",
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

    async def list_pods(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ContainerAppPodInfo]:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/pods",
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
        return decode_response(response, list[ContainerAppPodInfo])

    async def list_pod_logs(
        self,
        organization_id: UUID,
        app_id: UUID,
        pod_name: str,
        *,
        tail_lines: int | None = None,
        previous: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncEventStream:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs`.

        :param tail_lines: Number of tail lines to start from (default: 100)
        :param previous: Read logs from the previous (last terminated) container instance so crash-loop output survives a restart (default: false)"""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                    "pod_name": pod_name,
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                        "previous": previous,
                    },
                ),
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
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ContainerAppResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps`."""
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

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        enabled: bool,
        image_repository: str,
        image_tag: str,
        name: str,
        custom_domains: builtins.list[CustomDomainInput] | None = None,
        custom_resources: CustomResourceInput | None | Unset = UNSET,
        env: builtins.list[EnvVarInput] | None = None,
        expose_to_internet: bool | None = None,
        file_mounts: builtins.list[FileMountInput] | None = None,
        health_check_path: str | None | Unset = UNSET,
        health_check_port: int | None | Unset = UNSET,
        image_pull_secrets: builtins.list[str] | None = None,
        metrics: ContainerAppMetrics | None | Unset = UNSET,
        persistence: builtins.list[PersistenceInput] | None = None,
        port: int | None | Unset = UNSET,
        ports: builtins.list[ContainerAppPortInput] | None = None,
        replicas: int | None = None,
        resource_mode: ResourceMode | ResourceModeLiteral | None | Unset = UNSET,
        resource_tier: ResourceTier | ResourceTierLiteral | None | Unset = UNSET,
        secret_refs: builtins.list[SecretRefInput] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd`.

        :param custom_domains: Bring-your-own custom domains. Each FQDN's apex must have a `Verified` `DomainVerification` for the operator to provision a route + cert; otherwise the per-domain status sits in `PendingVerification` until the user completes ownership verification.
        :param expose_to_internet: Whether to create internet-facing routes (platform host route and custom-domain routes) for this app. Defaults to `false` — new apps are private by default. When `false`, the operator keeps the ClusterIP Service so the app is still reachable in-cluster. Set to `true` to opt into a public endpoint explicitly.
        :param file_mounts: Files to mount into the container at startup. Each entry is either an inline literal or a reference to a platform secret. Inline content is hard-capped at 8 KiB per file and 32 KiB total across all entries — file mounts are for small configs, not data.
        :param image_pull_secrets: Names of secrets from the secret store to use as image pull secrets.
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param persistence: Persistent volumes attached to the container. Each entry is reconciled into a `PersistentVolumeClaim` owned by the `ContainerApp`. Capped at 8 entries. PVCs are always `ReadWriteOnce`; `size` and `storageClass` are immutable after creation in v1 — volume expansion is not yet supported.
        :param port: **Deprecated — use `ports`.** Written to the CR only when supplied, so a request that omits it leaves the field off the spec entirely.
        :param ports: Ports the container listens on. When non-empty this replaces `port`. Only the primary port gets a public route; the others are reachable in-cluster through the app's Service."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateContainerAppCrdRequestBody(
                        custom_domains=custom_domains,
                        custom_resources=custom_resources,
                        enabled=enabled,
                        env=env,
                        expose_to_internet=expose_to_internet,
                        file_mounts=file_mounts,
                        health_check_path=health_check_path,
                        health_check_port=health_check_port,
                        image_pull_secrets=image_pull_secrets,
                        image_repository=image_repository,
                        image_tag=image_tag,
                        metrics=metrics,
                        name=name,
                        persistence=persistence,
                        port=port,
                        ports=ports,
                        replicas=replicas,
                        resource_mode=t.cast(
                            "ResourceMode | None | Unset", resource_mode
                        ),
                        resource_tier=t.cast(
                            "ResourceTier | None | Unset", resource_tier
                        ),
                        secret_refs=secret_refs,
                    ),
                    CreateContainerAppCrdRequestBody,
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


class AsyncContainerAppsWithRawResponse:
    """The methods of :class:`AsyncContainerApps`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncContainerApps) -> None:
        self.list_caas_resource_tiers = async_to_raw_response_wrapper(
            resource.list_caas_resource_tiers
        )
        self.test_oci_login = async_to_raw_response_wrapper(resource.test_oci_login)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)
        self.crd_restart = async_to_raw_response_wrapper(resource.crd_restart)
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)
        self.list_pods = async_to_raw_response_wrapper(resource.list_pods)
        self.list_pod_logs = async_to_raw_response_wrapper(resource.list_pod_logs)
        self.check_custom_domain_availability = async_to_raw_response_wrapper(
            resource.check_custom_domain_availability
        )
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.retrieve_platform_url = async_to_raw_response_wrapper(
            resource.retrieve_platform_url
        )
        self.test_image_pull = async_to_raw_response_wrapper(resource.test_image_pull)


class ContainerApps(ApiBaseSync):
    """Container apps API."""

    @property
    def with_raw_response(self) -> ContainerAppsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ContainerAppsWithRawResponse(self)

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

        :param description: Optional free-text description. Pass `null` to clear an existing description.
        :param name: Human-readable display name. Must not be empty when provided.
        :param tags: Replacement tag list. Pass an empty array to clear all tags."""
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

    def retrieve_crd(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd",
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
        return decode_response(response, ContainerAppCrdSpecResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd",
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

    def update_crd(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        clear_health_check: bool | None | Unset = UNSET,
        clear_metrics: bool | None | Unset = UNSET,
        custom_domains: builtins.list[CustomDomainInput] | None | Unset = UNSET,
        custom_resources: CustomResourceInput | None | Unset = UNSET,
        enabled: bool | None | Unset = UNSET,
        env: builtins.list[EnvVarInput] | None | Unset = UNSET,
        expose_to_internet: bool | None | Unset = UNSET,
        file_mounts: builtins.list[FileMountInput] | None | Unset = UNSET,
        health_check_path: str | None | Unset = UNSET,
        health_check_port: int | None | Unset = UNSET,
        image_pull_secrets: builtins.list[str] | None | Unset = UNSET,
        image_repository: str | None | Unset = UNSET,
        image_tag: str | None | Unset = UNSET,
        metrics: ContainerAppMetrics | None | Unset = UNSET,
        persistence: builtins.list[PersistenceInput] | None | Unset = UNSET,
        port: int | None | Unset = UNSET,
        ports: builtins.list[ContainerAppPortInput] | None | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        resource_mode: ResourceMode | ResourceModeLiteral | None | Unset = UNSET,
        resource_tier: ResourceTier | ResourceTierLiteral | None | Unset = UNSET,
        resource_version: str | None | Unset = UNSET,
        secret_refs: builtins.list[SecretRefInput] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`.

        :param clear_health_check: When `true`, removes any existing health check from the spec. Mutually exclusive with `health_check_path` / `health_check_port`: sending both returns a 400 Bad Request.
        :param clear_metrics: When `true`, removes the metrics declaration. Mutually exclusive with `metrics`.
        :param custom_domains: Custom domains to expose the app on. PATCH semantics: `null` (omit) leaves existing entries alone; an empty array clears them; a non-empty array replaces the full list.
        :param enabled: Stop (`false`) or start (`true`) the application. `false` scales the workload to zero while keeping `replicas` in the spec; `true` runs that count again. Starting an app whose `replicas` is 0 (scaled down by hand) restores one replica unless `replicas` is set in the same call. Omit to leave the current value unchanged.
        :param expose_to_internet: When set, flips internet exposure on or off. `false` removes the platform host route and all custom-domain routes while keeping the ClusterIP Service. `true` restores them. Omit to leave the current value unchanged.
        :param file_mounts: Files to mount into the container. PATCH semantics: `null` (omit) leaves existing entries alone; an empty array clears them; a non-empty array replaces the full list. Subject to the same per-file and total inline size caps as `POST`.
        :param image_pull_secrets: Names of secrets from the secret store to use as image pull secrets. Replaces existing pull secrets when set.
        :param persistence: Persistent volumes attached to the container. PATCH semantics: `null` (omit) leaves existing entries alone; an empty array removes every entry from the spec; a non-empty array replaces the full list.  Note: removing an entry does NOT delete the underlying PVC. The operator surfaces `PersistenceReady=False` (`OrphanPersistenceVolumes`) listing the now-unreferenced PVCs and leaves them intact so data is never lost by accident. The only way to release the volumes is to delete the `ContainerApp` itself, at which point owner-reference GC releases the underlying PVs per the StorageClass `reclaimPolicy`.  `size` and `storageClass` are immutable per entry — the operator surfaces `PersistenceReady=False` (`ImmutablePersistenceChanged`) and refuses to apply the workload until the change is reverted. Adding or removing entries is allowed (subject to the orphan behavior above).
        :param port: **Deprecated — use `ports`.** Ignored by the operator once the spec carries a non-empty `ports`.
        :param ports: Ports the container listens on. PATCH semantics: `null` (omit) leaves existing entries alone; an empty array clears them, falling back to the deprecated single `port`; a non-empty array replaces the full list.
        :param resource_version: If set, the patch will be rejected with 409 Conflict when the live object's resourceVersion differs. Recommended for any UI-driven edit to prevent silent last-write-wins on concurrent modifications."""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                json_body=to_json_value(
                    PatchContainerAppCrdRequestBody(
                        clear_health_check=clear_health_check,
                        clear_metrics=clear_metrics,
                        custom_domains=custom_domains,
                        custom_resources=custom_resources,
                        enabled=enabled,
                        env=env,
                        expose_to_internet=expose_to_internet,
                        file_mounts=file_mounts,
                        health_check_path=health_check_path,
                        health_check_port=health_check_port,
                        image_pull_secrets=image_pull_secrets,
                        image_repository=image_repository,
                        image_tag=image_tag,
                        metrics=metrics,
                        persistence=persistence,
                        port=port,
                        ports=ports,
                        replicas=replicas,
                        resource_mode=t.cast(
                            "ResourceMode | None | Unset", resource_mode
                        ),
                        resource_tier=t.cast(
                            "ResourceTier | None | Unset", resource_tier
                        ),
                        resource_version=resource_version,
                        secret_refs=secret_refs,
                    ),
                    PatchContainerAppCrdRequestBody,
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

    def crd_restart(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart",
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

    def list_pods(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ContainerAppPodInfo]:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/pods",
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
        return decode_response(response, list[ContainerAppPodInfo])

    def list_pod_logs(
        self,
        organization_id: UUID,
        app_id: UUID,
        pod_name: str,
        *,
        tail_lines: int | None = None,
        previous: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EventStream:
        """`GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs`.

        :param tail_lines: Number of tail lines to start from (default: 100)
        :param previous: Read logs from the previous (last terminated) container instance so crash-loop output survives a restart (default: false)"""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                    "pod_name": pod_name,
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                        "previous": previous,
                    },
                ),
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
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ContainerAppResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps`."""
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

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        enabled: bool,
        image_repository: str,
        image_tag: str,
        name: str,
        custom_domains: builtins.list[CustomDomainInput] | None = None,
        custom_resources: CustomResourceInput | None | Unset = UNSET,
        env: builtins.list[EnvVarInput] | None = None,
        expose_to_internet: bool | None = None,
        file_mounts: builtins.list[FileMountInput] | None = None,
        health_check_path: str | None | Unset = UNSET,
        health_check_port: int | None | Unset = UNSET,
        image_pull_secrets: builtins.list[str] | None = None,
        metrics: ContainerAppMetrics | None | Unset = UNSET,
        persistence: builtins.list[PersistenceInput] | None = None,
        port: int | None | Unset = UNSET,
        ports: builtins.list[ContainerAppPortInput] | None = None,
        replicas: int | None = None,
        resource_mode: ResourceMode | ResourceModeLiteral | None | Unset = UNSET,
        resource_tier: ResourceTier | ResourceTierLiteral | None | Unset = UNSET,
        secret_refs: builtins.list[SecretRefInput] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd`.

        :param custom_domains: Bring-your-own custom domains. Each FQDN's apex must have a `Verified` `DomainVerification` for the operator to provision a route + cert; otherwise the per-domain status sits in `PendingVerification` until the user completes ownership verification.
        :param expose_to_internet: Whether to create internet-facing routes (platform host route and custom-domain routes) for this app. Defaults to `false` — new apps are private by default. When `false`, the operator keeps the ClusterIP Service so the app is still reachable in-cluster. Set to `true` to opt into a public endpoint explicitly.
        :param file_mounts: Files to mount into the container at startup. Each entry is either an inline literal or a reference to a platform secret. Inline content is hard-capped at 8 KiB per file and 32 KiB total across all entries — file mounts are for small configs, not data.
        :param image_pull_secrets: Names of secrets from the secret store to use as image pull secrets.
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param persistence: Persistent volumes attached to the container. Each entry is reconciled into a `PersistentVolumeClaim` owned by the `ContainerApp`. Capped at 8 entries. PVCs are always `ReadWriteOnce`; `size` and `storageClass` are immutable after creation in v1 — volume expansion is not yet supported.
        :param port: **Deprecated — use `ports`.** Written to the CR only when supplied, so a request that omits it leaves the field off the spec entirely.
        :param ports: Ports the container listens on. When non-empty this replaces `port`. Only the primary port gets a public route; the others are reachable in-cluster through the app's Service."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateContainerAppCrdRequestBody(
                        custom_domains=custom_domains,
                        custom_resources=custom_resources,
                        enabled=enabled,
                        env=env,
                        expose_to_internet=expose_to_internet,
                        file_mounts=file_mounts,
                        health_check_path=health_check_path,
                        health_check_port=health_check_port,
                        image_pull_secrets=image_pull_secrets,
                        image_repository=image_repository,
                        image_tag=image_tag,
                        metrics=metrics,
                        name=name,
                        persistence=persistence,
                        port=port,
                        ports=ports,
                        replicas=replicas,
                        resource_mode=t.cast(
                            "ResourceMode | None | Unset", resource_mode
                        ),
                        resource_tier=t.cast(
                            "ResourceTier | None | Unset", resource_tier
                        ),
                        secret_refs=secret_refs,
                    ),
                    CreateContainerAppCrdRequestBody,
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


class ContainerAppsWithRawResponse:
    """The methods of :class:`ContainerApps`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ContainerApps) -> None:
        self.list_caas_resource_tiers = to_raw_response_wrapper(
            resource.list_caas_resource_tiers
        )
        self.test_oci_login = to_raw_response_wrapper(resource.test_oci_login)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)
        self.crd_restart = to_raw_response_wrapper(resource.crd_restart)
        self.list_logs = to_raw_response_wrapper(resource.list_logs)
        self.list_pods = to_raw_response_wrapper(resource.list_pods)
        self.list_pod_logs = to_raw_response_wrapper(resource.list_pod_logs)
        self.check_custom_domain_availability = to_raw_response_wrapper(
            resource.check_custom_domain_availability
        )
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.retrieve_platform_url = to_raw_response_wrapper(
            resource.retrieve_platform_url
        )
        self.test_image_pull = to_raw_response_wrapper(resource.test_image_pull)
