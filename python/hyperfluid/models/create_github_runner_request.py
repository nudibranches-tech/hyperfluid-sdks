# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .github_runner_scope import GithubRunnerScope, GithubRunnerScopeParam
    from .runner_flavor_dto import RunnerFlavorDto, RunnerFlavorDtoParam
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class CreateGithubRunnerRequest(BaseModel):
    """Request body for creating a pool of GitHub runners."""

    connection: str
    """Name of the `GithubConnection` holding the credential (as returned by
    the connections API — the leaf name, not the full secret path)."""

    name: str
    """Pool name — must be a valid DNS-1123 label, at most 45 characters
    (GitHub's runner scale-set name limit). The value workflows put in
    `runs-on:` is the registered scale-set name the platform derives from
    it and reports back as `status.runner_scale_set_name`."""

    scope: GithubRunnerScope | GithubRunnerScopeParam

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET

    max_runners: int | None | Unset = UNSET
    """Ceiling on concurrent runners. Defaults to 3."""

    min_runners: int | None | Unset = UNSET
    """Warm runners kept idle. Defaults to 0 (scale-to-zero)."""

    runner_group: str | None | Unset = UNSET
    """GitHub runner group (org scope only). Defaults to GitHub's default group."""

    runner_image: str | None | Unset = UNSET
    """Runner container image override. Defaults to the platform-pinned
    `ghcr.io/actions/actions-runner` release."""

    runs_on: str | None | Unset = UNSET
    """The name this pool registers under with GitHub — **the value workflows
    put in `runs-on:`**, and the only thing GitHub schedules a job on for a
    runner scale set."""


class _CreateGithubRunnerRequestParamRequired(t.TypedDict):
    connection: str
    """Name of the `GithubConnection` holding the credential (as returned by
    the connections API — the leaf name, not the full secret path)."""

    name: str
    """Pool name — must be a valid DNS-1123 label, at most 45 characters
    (GitHub's runner scale-set name limit). The value workflows put in
    `runs-on:` is the registered scale-set name the platform derives from
    it and reports back as `status.runner_scale_set_name`."""

    scope: GithubRunnerScope | GithubRunnerScopeParam


class CreateGithubRunnerRequestParam(
    _CreateGithubRunnerRequestParamRequired, total=False
):
    """The JSON of :class:`CreateGithubRunnerRequest` as a dict, keyed by its JSON names: methods take either."""

    egress: WorkloadEgress | WorkloadEgressParam | None

    flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None

    max_runners: int | None
    """Ceiling on concurrent runners. Defaults to 3."""

    min_runners: int | None
    """Warm runners kept idle. Defaults to 0 (scale-to-zero)."""

    runner_group: str | None
    """GitHub runner group (org scope only). Defaults to GitHub's default group."""

    runner_image: str | None
    """Runner container image override. Defaults to the platform-pinned
    `ghcr.io/actions/actions-runner` release."""

    runs_on: str | None
    """The name this pool registers under with GitHub — **the value workflows
    put in `runs-on:`**, and the only thing GitHub schedules a job on for a
    runner scale set."""
