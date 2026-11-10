# this file is @generated
"""Forgejo runners API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateForgejoRunnerRequest,
    ForgejoRunnerResponse,
    RunnerFlavorDto,
    UpdateForgejoRunnerRequest,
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
        RunnerFlavorDtoParam,
    )


class AsyncForgejoRunners(ApiBaseAsync):
    """Forgejo runners API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncForgejoRunnersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncForgejoRunnersWithRawResponse(self)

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
    ) -> builtins.list[ForgejoRunnerResponse]:
        """List all `ForgejoRunner` CRs for the harbor.

        Filters by the `hyperfluid.nudibranches.tech/harbor-id` label set on
        creation, so runners from other harbors sharing the same org namespace are
        excluded."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners",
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
        return decode_response(response, list[ForgejoRunnerResponse])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        allowlists: builtins.list[str] | None = None,
        extra_egress_fqdns: builtins.list[str] | None | Unset = UNSET,
        flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET,
        labels: builtins.list[str] | None | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        runner_image: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ForgejoRunnerResponse:
        """Create a `ForgejoRunner` CR for the harbor's forge.

        The forge coordinates are resolved automatically from `harbor_id` —
        the caller never supplies `forge_namespace` or `forge_container_app`
        directly.  Returns 201 on success; 409 if a runner with that name already
        exists in the forge namespace.

        ## CI registry wiring (best-effort, console-internal)

        After the CR is created the console automatically:
        1. Creates (or rotates) a harbor-scoped service account with the `editor`
           role so CI jobs can pull, push, and delete images within the harbor's
           registry projects.
        2. Sets three org-level Forgejo Actions secrets (`REGISTRY_HOST`,
           `REGISTRY_USERNAME`, `REGISTRY_PASSWORD`) so workflow steps can
           `docker login` without any manual configuration.

        The registry host (`<org>.rg.<base-domain>`) is injected into
        `spec.extra_egress_fqdns` so the operator's `CiliumNetworkPolicy` allows
        outbound HTTPS to the registry from inside the Kata microVM.

        On clusters with a private platform CA (mkcert / corporate PKI) the
        operator additionally mounts the CA cert into the `dind` sidecar at
        `/etc/docker/certs.d/<registry_host>/ca.crt`; this is driven by
        `spec.registry_host` (set here) and the operator's `platform_ca_cert_b64`.

        **Provisioning failures do not roll back the CR.** The runner itself is
        functional regardless. If provisioning fails it is logged as a warning;
        deleting and re-creating the runner retries it (idempotent via Vault).
        The best-effort choice matches the operator's own pattern of decoupling
        CR creation from reconciliation: the CR is the authority, wiring is async.

        :param allowlists: Names of this harbor's egress allow-lists (the same lists Dev Workstations attach) whose FQDNs the runner may also reach.
        :param extra_egress_fqdns: Extra FQDNs the runner's `CiliumNetworkPolicy` allows egress to, beyond the mandatory set (in-cluster forge + console token endpoint). Hostnames only (HTTPS/443), validated like a workstation's extra FQDNs.
        :param labels: Forgejo runner labels assigned during registration (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:` tags the runner accepts.
        :param name: CR name — must be a valid DNS-1123 label: lowercase alphanumeric characters and hyphens only, 1–63 chars, cannot start or end with a hyphen.
        :param replicas: Number of runner pod replicas. Defaults to 1.
        :param runner_image: Runner container image. Defaults to the pinned Forgejo runner release (`DEFAULT_RUNNER_IMAGE`). Override to pin a different tag or use a custom image compatible with the Forgejo runner binary CLI."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateForgejoRunnerRequest(
                        allowlists=allowlists,
                        extra_egress_fqdns=extra_egress_fqdns,
                        flavor=flavor,
                        labels=labels,
                        name=name,
                        replicas=replicas,
                        runner_image=runner_image,
                    ),
                    CreateForgejoRunnerRequest,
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
        return decode_response(response, ForgejoRunnerResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ForgejoRunnerResponse:
        """Get a single `ForgejoRunner` CR by name.

        Useful for polling status while the operator provisions the runner."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, ForgejoRunnerResponse)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a `ForgejoRunner` CR by name.

        Idempotent: returns 204 even when the CR does not exist (already deleted or
        never created).  The operator's finalizer will clean up the Pod and
        `CiliumNetworkPolicy` before the CR is fully removed."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        allowlists: builtins.list[str] | None | Unset = UNSET,
        extra_egress_fqdns: builtins.list[str] | None | Unset = UNSET,
        flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET,
        labels: builtins.list[str] | None | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        runner_image: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ForgejoRunnerResponse:
        """Partially update a `ForgejoRunner` CR.

        Only the fields present in the body are written. Sizing and label changes
        roll the runner Deployment; egress changes re-render the network policy in
        place. The platform registry host stays in `extra_egress_fqdns` whatever the
        caller sends, and every attached allow-list must exist in this harbor.

        :param allowlists: Replacement allow-list references. An empty list detaches them all.
        :param extra_egress_fqdns: Replacement extra egress FQDNs. The platform registry host the console injected at creation is always kept, so an empty list leaves only that.
        :param labels: Replacement registration labels. An empty list clears them (the runner then only accepts jobs without a label constraint).
        :param replicas: New replica count; must be at least 1.
        :param runner_image: Replacement runner image. An empty string returns the runner to the platform default, which is resolved at reconcile time."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    UpdateForgejoRunnerRequest(
                        allowlists=allowlists,
                        extra_egress_fqdns=extra_egress_fqdns,
                        flavor=flavor,
                        labels=labels,
                        replicas=replicas,
                        runner_image=runner_image,
                    ),
                    UpdateForgejoRunnerRequest,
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
        return decode_response(response, ForgejoRunnerResponse)


class AsyncForgejoRunnersWithRawResponse:
    """The methods of :class:`AsyncForgejoRunners`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncForgejoRunners) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)


class ForgejoRunners(ApiBaseSync):
    """Forgejo runners API."""

    @property
    def with_raw_response(self) -> ForgejoRunnersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ForgejoRunnersWithRawResponse(self)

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
    ) -> builtins.list[ForgejoRunnerResponse]:
        """List all `ForgejoRunner` CRs for the harbor.

        Filters by the `hyperfluid.nudibranches.tech/harbor-id` label set on
        creation, so runners from other harbors sharing the same org namespace are
        excluded."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners",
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
        return decode_response(response, list[ForgejoRunnerResponse])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        allowlists: builtins.list[str] | None = None,
        extra_egress_fqdns: builtins.list[str] | None | Unset = UNSET,
        flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET,
        labels: builtins.list[str] | None | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        runner_image: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ForgejoRunnerResponse:
        """Create a `ForgejoRunner` CR for the harbor's forge.

        The forge coordinates are resolved automatically from `harbor_id` —
        the caller never supplies `forge_namespace` or `forge_container_app`
        directly.  Returns 201 on success; 409 if a runner with that name already
        exists in the forge namespace.

        ## CI registry wiring (best-effort, console-internal)

        After the CR is created the console automatically:
        1. Creates (or rotates) a harbor-scoped service account with the `editor`
           role so CI jobs can pull, push, and delete images within the harbor's
           registry projects.
        2. Sets three org-level Forgejo Actions secrets (`REGISTRY_HOST`,
           `REGISTRY_USERNAME`, `REGISTRY_PASSWORD`) so workflow steps can
           `docker login` without any manual configuration.

        The registry host (`<org>.rg.<base-domain>`) is injected into
        `spec.extra_egress_fqdns` so the operator's `CiliumNetworkPolicy` allows
        outbound HTTPS to the registry from inside the Kata microVM.

        On clusters with a private platform CA (mkcert / corporate PKI) the
        operator additionally mounts the CA cert into the `dind` sidecar at
        `/etc/docker/certs.d/<registry_host>/ca.crt`; this is driven by
        `spec.registry_host` (set here) and the operator's `platform_ca_cert_b64`.

        **Provisioning failures do not roll back the CR.** The runner itself is
        functional regardless. If provisioning fails it is logged as a warning;
        deleting and re-creating the runner retries it (idempotent via Vault).
        The best-effort choice matches the operator's own pattern of decoupling
        CR creation from reconciliation: the CR is the authority, wiring is async.

        :param allowlists: Names of this harbor's egress allow-lists (the same lists Dev Workstations attach) whose FQDNs the runner may also reach.
        :param extra_egress_fqdns: Extra FQDNs the runner's `CiliumNetworkPolicy` allows egress to, beyond the mandatory set (in-cluster forge + console token endpoint). Hostnames only (HTTPS/443), validated like a workstation's extra FQDNs.
        :param labels: Forgejo runner labels assigned during registration (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:` tags the runner accepts.
        :param name: CR name — must be a valid DNS-1123 label: lowercase alphanumeric characters and hyphens only, 1–63 chars, cannot start or end with a hyphen.
        :param replicas: Number of runner pod replicas. Defaults to 1.
        :param runner_image: Runner container image. Defaults to the pinned Forgejo runner release (`DEFAULT_RUNNER_IMAGE`). Override to pin a different tag or use a custom image compatible with the Forgejo runner binary CLI."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateForgejoRunnerRequest(
                        allowlists=allowlists,
                        extra_egress_fqdns=extra_egress_fqdns,
                        flavor=flavor,
                        labels=labels,
                        name=name,
                        replicas=replicas,
                        runner_image=runner_image,
                    ),
                    CreateForgejoRunnerRequest,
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
        return decode_response(response, ForgejoRunnerResponse)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ForgejoRunnerResponse:
        """Get a single `ForgejoRunner` CR by name.

        Useful for polling status while the operator provisions the runner."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, ForgejoRunnerResponse)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a `ForgejoRunner` CR by name.

        Idempotent: returns 204 even when the CR does not exist (already deleted or
        never created).  The operator's finalizer will clean up the Pod and
        `CiliumNetworkPolicy` before the CR is fully removed."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        allowlists: builtins.list[str] | None | Unset = UNSET,
        extra_egress_fqdns: builtins.list[str] | None | Unset = UNSET,
        flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET,
        labels: builtins.list[str] | None | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        runner_image: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ForgejoRunnerResponse:
        """Partially update a `ForgejoRunner` CR.

        Only the fields present in the body are written. Sizing and label changes
        roll the runner Deployment; egress changes re-render the network policy in
        place. The platform registry host stays in `extra_egress_fqdns` whatever the
        caller sends, and every attached allow-list must exist in this harbor.

        :param allowlists: Replacement allow-list references. An empty list detaches them all.
        :param extra_egress_fqdns: Replacement extra egress FQDNs. The platform registry host the console injected at creation is always kept, so an empty list leaves only that.
        :param labels: Replacement registration labels. An empty list clears them (the runner then only accepts jobs without a label constraint).
        :param replicas: New replica count; must be at least 1.
        :param runner_image: Replacement runner image. An empty string returns the runner to the platform default, which is resolved at reconcile time."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/forgejo-runners/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    UpdateForgejoRunnerRequest(
                        allowlists=allowlists,
                        extra_egress_fqdns=extra_egress_fqdns,
                        flavor=flavor,
                        labels=labels,
                        replicas=replicas,
                        runner_image=runner_image,
                    ),
                    UpdateForgejoRunnerRequest,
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
        return decode_response(response, ForgejoRunnerResponse)


class ForgejoRunnersWithRawResponse:
    """The methods of :class:`ForgejoRunners`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ForgejoRunners) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
