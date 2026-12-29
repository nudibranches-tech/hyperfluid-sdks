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
    WorkloadEgress,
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
        WorkloadEgressParam,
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
        """List the environment's Forgejo runners.

        The runners of other environments are not listed."""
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
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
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
        """Create a runner for the environment's forge. 409 if a runner with that name
        already exists.

        The forge coordinates are resolved automatically from `harbor_id` —
        the caller never supplies `forge_namespace` or `forge_container_app`
        directly.

        :param labels: Forgejo runner labels assigned during registration (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:` tags the runner accepts.
        :param name: Runner name, a valid DNS-1123 label: lowercase alphanumeric characters and hyphens only, 1–63 chars, cannot start or end with a hyphen.
        :param replicas: Number of runner pod replicas. Defaults to 1.
        :param runner_image: Runner container image. Defaults to the pinned Forgejo runner release. Override to pin a different tag or use a custom image compatible with the Forgejo runner binary CLI."""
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
                        egress=egress,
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
        """Get a Forgejo runner by name.

        Useful for polling status while the platform provisions the runner."""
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
        """Delete a Forgejo runner by name.

        Idempotent: returns 204 even when the runner does not exist."""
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
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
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
        """Partially update a Forgejo runner.

        Only the fields present in the body are written. A sizing or label change restarts the
        runner; an egress change applies in place. Every newly attached egress list must exist
        in this environment.

        :param labels: Replacement registration labels. An empty list clears them (the runner then only accepts jobs without a label constraint).
        :param replicas: New replica count; must be at least 1.
        :param runner_image: Replacement runner image. An empty string returns the runner to the platform default."""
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
                        egress=egress,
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
        """List the environment's Forgejo runners.

        The runners of other environments are not listed."""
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
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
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
        """Create a runner for the environment's forge. 409 if a runner with that name
        already exists.

        The forge coordinates are resolved automatically from `harbor_id` —
        the caller never supplies `forge_namespace` or `forge_container_app`
        directly.

        :param labels: Forgejo runner labels assigned during registration (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:` tags the runner accepts.
        :param name: Runner name, a valid DNS-1123 label: lowercase alphanumeric characters and hyphens only, 1–63 chars, cannot start or end with a hyphen.
        :param replicas: Number of runner pod replicas. Defaults to 1.
        :param runner_image: Runner container image. Defaults to the pinned Forgejo runner release. Override to pin a different tag or use a custom image compatible with the Forgejo runner binary CLI."""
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
                        egress=egress,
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
        """Get a Forgejo runner by name.

        Useful for polling status while the platform provisions the runner."""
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
        """Delete a Forgejo runner by name.

        Idempotent: returns 204 even when the runner does not exist."""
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
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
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
        """Partially update a Forgejo runner.

        Only the fields present in the body are written. A sizing or label change restarts the
        runner; an egress change applies in place. Every newly attached egress list must exist
        in this environment.

        :param labels: Replacement registration labels. An empty list clears them (the runner then only accepts jobs without a label constraint).
        :param replicas: New replica count; must be at least 1.
        :param runner_image: Replacement runner image. An empty string returns the runner to the platform default."""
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
                        egress=egress,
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
