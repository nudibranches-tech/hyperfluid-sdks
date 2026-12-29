# this file is @generated
"""Git hub runners API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateGithubConnectionRequest,
    CreateGithubRunnerRequest,
    GithubConnectionCredentialDto,
    GithubConnectionResponse,
    GithubConnectionTarget,
    GithubRunnerResponse,
    GithubRunnerScope,
    RunnerFlavorDto,
    UpdateGithubConnectionRequest,
    UpdateGithubRunnerRequest,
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
        GithubConnectionCredentialDtoParam,
        GithubRunnerScopeParam,
        RunnerFlavorDtoParam,
        WorkloadEgressParam,
    )


class AsyncGitHubRunners(ApiBaseAsync):
    """Git hub runners API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncGitHubRunnersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncGitHubRunnersWithRawResponse(self)

    async def list_organization_github_connections(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[GithubConnectionResponse]:
        """List the org's `GithubConnection`s (metadata only, never credentials)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/github-connections",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, list[GithubConnectionResponse])

    async def create_organization_github_connection(
        self,
        organization_id: UUID,
        *,
        credential: GithubConnectionCredentialDto | GithubConnectionCredentialDtoParam,
        name: str,
        base_url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GithubConnectionResponse:
        """Create a `GithubConnection`: an org-scoped user-secret holding the GitHub
        credential (PAT or App key). Write-only — no read endpoint ever returns it.

        The credential is checked against GitHub before it is stored. When GitHub refuses it,
        the 400 carries GitHub's own message ("Bad credentials", "Integration not found", …).

        :param base_url: GitHub base URL. Defaults to `https://github.com`; set for GHES.
        :param name: Connection name — a DNS-1123-style label (lowercase alphanumerics and hyphens), unique per organization."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/github-connections",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateGithubConnectionRequest(
                        base_url=base_url,
                        credential=credential,
                        name=name,
                    ),
                    CreateGithubConnectionRequest,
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
        return decode_response(response, GithubConnectionResponse)

    async def update_organization_github_connection(
        self,
        organization_id: UUID,
        name: str,
        *,
        credential: GithubConnectionCredentialDto | GithubConnectionCredentialDtoParam,
        base_url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GithubConnectionResponse:
        """Update a `GithubConnection` in place: rotate the stored credential, and
        optionally move the connection to a different GitHub host.

        The credential is always required, because the stored one is never returned. It is
        checked against GitHub before anything is overwritten, so a refused credential changes
        nothing.

        :param base_url: GitHub base URL. Absent keeps the stored host; changing it is refused while any runner pool still registers against the old one."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/github-connections/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    UpdateGithubConnectionRequest(
                        base_url=base_url,
                        credential=credential,
                    ),
                    UpdateGithubConnectionRequest,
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
        return decode_response(response, GithubConnectionResponse)

    async def delete_organization_github_connection(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a `GithubConnection` by name.

        Answers 409 while a pool still references the connection: delete its pools first."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/github-connections/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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

    async def list_organization_github_connection_targets(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[GithubConnectionTarget]:
        """List every org/user a stored connection can register a runner pool on.

        Each target carries the organization login (the value `scope` needs) and, for a GitHub
        App, the installation id."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/github-connections/{name}/targets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, list[GithubConnectionTarget])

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
    ) -> builtins.list[GithubRunnerResponse]:
        """List the environment's GitHub runner pools."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners",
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
        return decode_response(response, list[GithubRunnerResponse])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        connection: str,
        name: str,
        scope: GithubRunnerScope | GithubRunnerScopeParam,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET,
        max_runners: int | None | Unset = UNSET,
        min_runners: int | None | Unset = UNSET,
        runner_group: str | None | Unset = UNSET,
        runner_image: str | None | Unset = UNSET,
        runs_on: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GithubRunnerResponse:
        """Create a GitHub runner pool in the environment. 409 if a pool with that name
        already exists.

        The GitHub connection it names must exist.

        :param connection: Name of the `GithubConnection` holding the credential (as returned by the connections API — the leaf name, not the full secret path).
        :param max_runners: Ceiling on concurrent runners. Defaults to 3.
        :param min_runners: Warm runners kept idle. Defaults to 0 (scale-to-zero).
        :param name: Pool name — must be a valid DNS-1123 label, at most 45 characters (GitHub's runner scale-set name limit). The value workflows put in `runs-on:` is the registered scale-set name the platform derives from it and reports back as `status.runner_scale_set_name`.
        :param runner_group: GitHub runner group (org scope only). Defaults to GitHub's default group.
        :param runner_image: Runner container image override. Defaults to the platform-pinned `ghcr.io/actions/actions-runner` release.
        :param runs_on: The name this pool registers under with GitHub — **the value workflows put in `runs-on:`**, and the only thing GitHub schedules a job on for a runner scale set."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateGithubRunnerRequest(
                        connection=connection,
                        egress=egress,
                        flavor=flavor,
                        max_runners=max_runners,
                        min_runners=min_runners,
                        name=name,
                        runner_group=runner_group,
                        runner_image=runner_image,
                        runs_on=runs_on,
                        scope=scope,
                    ),
                    CreateGithubRunnerRequest,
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
        return decode_response(response, GithubRunnerResponse)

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
    ) -> GithubRunnerResponse:
        """Get a GitHub runner pool and its status by name."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}",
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
        return decode_response(response, GithubRunnerResponse)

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
        """Delete a GitHub runner pool by name.

        Idempotent: 204 even when already absent."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}",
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
        connection: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET,
        max_runners: int | None | Unset = UNSET,
        min_runners: int | None | Unset = UNSET,
        runner_group: str | None | Unset = UNSET,
        runner_image: str | None | Unset = UNSET,
        runs_on: str | None | Unset = UNSET,
        scope: GithubRunnerScope | GithubRunnerScopeParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GithubRunnerResponse:
        """Edit a `GithubRunner` pool in place.

        The pool stays registered with GitHub: its `runs-on:` target and its running jobs are
        kept.

        :param connection: Move the pool to a different `GithubConnection` — the leaf name, same value `CreateGithubRunnerRequest.connection` takes. Used to swap in a rotated credential without deregistering the scale set. The new connection must point at the same GitHub host as the current one.
        :param max_runners: New concurrency ceiling. Live resize, same as `min_runners`.
        :param min_runners: New warm-runner floor. Applied without recreating pods.
        :param runner_group: New GitHub runner group (org scope only). Send `""` to fall back to GitHub's default group.
        :param runner_image: New runner container image. Rolls the runner template, same as `flavor`. Send `""` to go back to the platform-pinned default.
        :param runs_on: New `runs-on:` name. Send `""` to go back to the name Hyperfluid derives from the pool name."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}",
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
                    UpdateGithubRunnerRequest(
                        connection=connection,
                        egress=egress,
                        flavor=flavor,
                        max_runners=max_runners,
                        min_runners=min_runners,
                        runner_group=runner_group,
                        runner_image=runner_image,
                        runs_on=runs_on,
                        scope=scope,
                    ),
                    UpdateGithubRunnerRequest,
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
        return decode_response(response, GithubRunnerResponse)


class AsyncGitHubRunnersWithRawResponse:
    """The methods of :class:`AsyncGitHubRunners`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncGitHubRunners) -> None:
        self.list_organization_github_connections = async_to_raw_response_wrapper(
            resource.list_organization_github_connections
        )
        self.create_organization_github_connection = async_to_raw_response_wrapper(
            resource.create_organization_github_connection
        )
        self.update_organization_github_connection = async_to_raw_response_wrapper(
            resource.update_organization_github_connection
        )
        self.delete_organization_github_connection = async_to_raw_response_wrapper(
            resource.delete_organization_github_connection
        )
        self.list_organization_github_connection_targets = (
            async_to_raw_response_wrapper(
                resource.list_organization_github_connection_targets
            )
        )
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)


class GitHubRunners(ApiBaseSync):
    """Git hub runners API."""

    @property
    def with_raw_response(self) -> GitHubRunnersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return GitHubRunnersWithRawResponse(self)

    def list_organization_github_connections(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[GithubConnectionResponse]:
        """List the org's `GithubConnection`s (metadata only, never credentials)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/github-connections",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, list[GithubConnectionResponse])

    def create_organization_github_connection(
        self,
        organization_id: UUID,
        *,
        credential: GithubConnectionCredentialDto | GithubConnectionCredentialDtoParam,
        name: str,
        base_url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GithubConnectionResponse:
        """Create a `GithubConnection`: an org-scoped user-secret holding the GitHub
        credential (PAT or App key). Write-only — no read endpoint ever returns it.

        The credential is checked against GitHub before it is stored. When GitHub refuses it,
        the 400 carries GitHub's own message ("Bad credentials", "Integration not found", …).

        :param base_url: GitHub base URL. Defaults to `https://github.com`; set for GHES.
        :param name: Connection name — a DNS-1123-style label (lowercase alphanumerics and hyphens), unique per organization."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/github-connections",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateGithubConnectionRequest(
                        base_url=base_url,
                        credential=credential,
                        name=name,
                    ),
                    CreateGithubConnectionRequest,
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
        return decode_response(response, GithubConnectionResponse)

    def update_organization_github_connection(
        self,
        organization_id: UUID,
        name: str,
        *,
        credential: GithubConnectionCredentialDto | GithubConnectionCredentialDtoParam,
        base_url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GithubConnectionResponse:
        """Update a `GithubConnection` in place: rotate the stored credential, and
        optionally move the connection to a different GitHub host.

        The credential is always required, because the stored one is never returned. It is
        checked against GitHub before anything is overwritten, so a refused credential changes
        nothing.

        :param base_url: GitHub base URL. Absent keeps the stored host; changing it is refused while any runner pool still registers against the old one."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/github-connections/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    UpdateGithubConnectionRequest(
                        base_url=base_url,
                        credential=credential,
                    ),
                    UpdateGithubConnectionRequest,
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
        return decode_response(response, GithubConnectionResponse)

    def delete_organization_github_connection(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a `GithubConnection` by name.

        Answers 409 while a pool still references the connection: delete its pools first."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/github-connections/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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

    def list_organization_github_connection_targets(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[GithubConnectionTarget]:
        """List every org/user a stored connection can register a runner pool on.

        Each target carries the organization login (the value `scope` needs) and, for a GitHub
        App, the installation id."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/github-connections/{name}/targets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, list[GithubConnectionTarget])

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
    ) -> builtins.list[GithubRunnerResponse]:
        """List the environment's GitHub runner pools."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners",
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
        return decode_response(response, list[GithubRunnerResponse])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        connection: str,
        name: str,
        scope: GithubRunnerScope | GithubRunnerScopeParam,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET,
        max_runners: int | None | Unset = UNSET,
        min_runners: int | None | Unset = UNSET,
        runner_group: str | None | Unset = UNSET,
        runner_image: str | None | Unset = UNSET,
        runs_on: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GithubRunnerResponse:
        """Create a GitHub runner pool in the environment. 409 if a pool with that name
        already exists.

        The GitHub connection it names must exist.

        :param connection: Name of the `GithubConnection` holding the credential (as returned by the connections API — the leaf name, not the full secret path).
        :param max_runners: Ceiling on concurrent runners. Defaults to 3.
        :param min_runners: Warm runners kept idle. Defaults to 0 (scale-to-zero).
        :param name: Pool name — must be a valid DNS-1123 label, at most 45 characters (GitHub's runner scale-set name limit). The value workflows put in `runs-on:` is the registered scale-set name the platform derives from it and reports back as `status.runner_scale_set_name`.
        :param runner_group: GitHub runner group (org scope only). Defaults to GitHub's default group.
        :param runner_image: Runner container image override. Defaults to the platform-pinned `ghcr.io/actions/actions-runner` release.
        :param runs_on: The name this pool registers under with GitHub — **the value workflows put in `runs-on:`**, and the only thing GitHub schedules a job on for a runner scale set."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateGithubRunnerRequest(
                        connection=connection,
                        egress=egress,
                        flavor=flavor,
                        max_runners=max_runners,
                        min_runners=min_runners,
                        name=name,
                        runner_group=runner_group,
                        runner_image=runner_image,
                        runs_on=runs_on,
                        scope=scope,
                    ),
                    CreateGithubRunnerRequest,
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
        return decode_response(response, GithubRunnerResponse)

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
    ) -> GithubRunnerResponse:
        """Get a GitHub runner pool and its status by name."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}",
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
        return decode_response(response, GithubRunnerResponse)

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
        """Delete a GitHub runner pool by name.

        Idempotent: 204 even when already absent."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}",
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
        connection: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET,
        max_runners: int | None | Unset = UNSET,
        min_runners: int | None | Unset = UNSET,
        runner_group: str | None | Unset = UNSET,
        runner_image: str | None | Unset = UNSET,
        runs_on: str | None | Unset = UNSET,
        scope: GithubRunnerScope | GithubRunnerScopeParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GithubRunnerResponse:
        """Edit a `GithubRunner` pool in place.

        The pool stays registered with GitHub: its `runs-on:` target and its running jobs are
        kept.

        :param connection: Move the pool to a different `GithubConnection` — the leaf name, same value `CreateGithubRunnerRequest.connection` takes. Used to swap in a rotated credential without deregistering the scale set. The new connection must point at the same GitHub host as the current one.
        :param max_runners: New concurrency ceiling. Live resize, same as `min_runners`.
        :param min_runners: New warm-runner floor. Applied without recreating pods.
        :param runner_group: New GitHub runner group (org scope only). Send `""` to fall back to GitHub's default group.
        :param runner_image: New runner container image. Rolls the runner template, same as `flavor`. Send `""` to go back to the platform-pinned default.
        :param runs_on: New `runs-on:` name. Send `""` to go back to the name Hyperfluid derives from the pool name."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/github-runners/{name}",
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
                    UpdateGithubRunnerRequest(
                        connection=connection,
                        egress=egress,
                        flavor=flavor,
                        max_runners=max_runners,
                        min_runners=min_runners,
                        runner_group=runner_group,
                        runner_image=runner_image,
                        runs_on=runs_on,
                        scope=scope,
                    ),
                    UpdateGithubRunnerRequest,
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
        return decode_response(response, GithubRunnerResponse)


class GitHubRunnersWithRawResponse:
    """The methods of :class:`GitHubRunners`, returning an :class:`APIResponse`."""

    def __init__(self, resource: GitHubRunners) -> None:
        self.list_organization_github_connections = to_raw_response_wrapper(
            resource.list_organization_github_connections
        )
        self.create_organization_github_connection = to_raw_response_wrapper(
            resource.create_organization_github_connection
        )
        self.update_organization_github_connection = to_raw_response_wrapper(
            resource.update_organization_github_connection
        )
        self.delete_organization_github_connection = to_raw_response_wrapper(
            resource.delete_organization_github_connection
        )
        self.list_organization_github_connection_targets = to_raw_response_wrapper(
            resource.list_organization_github_connection_targets
        )
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
