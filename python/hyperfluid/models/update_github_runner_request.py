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
class UpdateGithubRunnerRequest(BaseModel):
    """Request body for editing a `GithubRunner` pool in place."""

    connection: str | None | Unset = UNSET
    """Move the pool to a different `GithubConnection` — the leaf name, same
    value `CreateGithubRunnerRequest.connection` takes. Used to swap in a
    rotated credential without deregistering the scale set. The new
    connection must point at the same GitHub host as the current one."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET

    max_runners: int | None | Unset = UNSET
    """New concurrency ceiling. Live resize, same as `min_runners`."""

    min_runners: int | None | Unset = UNSET
    """New warm-runner floor. Applied without recreating pods."""

    runner_group: str | None | Unset = UNSET
    """New GitHub runner group (org scope only). Send `""` to fall back to
    GitHub's default group."""

    runner_image: str | None | Unset = UNSET
    """New runner container image. Rolls the runner template, same as
    `flavor`. Send `""` to go back to the platform-pinned default."""

    runs_on: str | None | Unset = UNSET
    """New `runs-on:` name. Send `""` to go back to the name Hyperfluid
    derives from the pool name."""

    scope: GithubRunnerScope | GithubRunnerScopeParam | None | Unset = UNSET


class UpdateGithubRunnerRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateGithubRunnerRequest` as a dict, keyed by its JSON names: methods take either."""

    connection: str | None
    """Move the pool to a different `GithubConnection` — the leaf name, same
    value `CreateGithubRunnerRequest.connection` takes. Used to swap in a
    rotated credential without deregistering the scale set. The new
    connection must point at the same GitHub host as the current one."""

    egress: WorkloadEgress | WorkloadEgressParam | None

    flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None

    max_runners: int | None
    """New concurrency ceiling. Live resize, same as `min_runners`."""

    min_runners: int | None
    """New warm-runner floor. Applied without recreating pods."""

    runner_group: str | None
    """New GitHub runner group (org scope only). Send `""` to fall back to
    GitHub's default group."""

    runner_image: str | None
    """New runner container image. Rolls the runner template, same as
    `flavor`. Send `""` to go back to the platform-pinned default."""

    runs_on: str | None
    """New `runs-on:` name. Send `""` to go back to the name Hyperfluid
    derives from the pool name."""

    scope: GithubRunnerScope | GithubRunnerScopeParam | None
