# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .github_runner_egress_mode_dto import (
        GithubRunnerEgressModeDto,
        GithubRunnerEgressModeDtoLiteral,
    )
    from .github_runner_scope import GithubRunnerScope, GithubRunnerScopeParam
    from .runner_flavor_dto import RunnerFlavorDto, RunnerFlavorDtoParam


@dataclasses.dataclass(kw_only=True)
class CreateGithubRunnerRequest(BaseModel):
    """Request body for creating a `GithubRunner` pool CR."""

    connection: str
    """Name of the `GithubConnection` holding the credential (as returned by
    the connections API — the leaf name, not the full secret path)."""

    name: str
    """Pool name — must be a valid DNS-1123 label, at most 45 characters
    (GitHub's runner scale-set name limit). The value workflows put in
    `runs-on:` is the registered scale-set name the operator derives from
    it and reports back as `status.runner_scale_set_name`."""

    scope: GithubRunnerScope | GithubRunnerScopeParam

    egress_mode: (
        GithubRunnerEgressModeDto | GithubRunnerEgressModeDtoLiteral | None | Unset
    ) = UNSET

    extra_egress_fqdns: list[str] | None | Unset = UNSET
    """Extra destinations the pool's network policy allows egress to, beyond
    the built-in GitHub Actions preset. `host` opens 443/TCP; `host:port`
    opens that port instead (`deb.debian.org:80`,
    `registry.corp.example:5000`)."""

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
    runner scale set.

    Absent (or empty) keeps the name Hyperfluid derives, `<name>-<digest>`,
    which is unique across the GitHub org by construction. Setting it
    trades that for a name you choose (`ubuntu-latest`,
    `hyperfluid-linux-l`, …); the request is rejected with a 409 if another
    pool on the same GitHub target and runner group already claims it."""


class _CreateGithubRunnerRequestParamRequired(t.TypedDict):
    connection: str
    """Name of the `GithubConnection` holding the credential (as returned by
    the connections API — the leaf name, not the full secret path)."""

    name: str
    """Pool name — must be a valid DNS-1123 label, at most 45 characters
    (GitHub's runner scale-set name limit). The value workflows put in
    `runs-on:` is the registered scale-set name the operator derives from
    it and reports back as `status.runner_scale_set_name`."""

    scope: GithubRunnerScope | GithubRunnerScopeParam


class CreateGithubRunnerRequestParam(
    _CreateGithubRunnerRequestParamRequired, total=False
):
    """The JSON of :class:`CreateGithubRunnerRequest` as a dict, keyed by its JSON names: methods take either."""

    egress_mode: GithubRunnerEgressModeDto | GithubRunnerEgressModeDtoLiteral | None

    extra_egress_fqdns: list[str] | None
    """Extra destinations the pool's network policy allows egress to, beyond
    the built-in GitHub Actions preset. `host` opens 443/TCP; `host:port`
    opens that port instead (`deb.debian.org:80`,
    `registry.corp.example:5000`)."""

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
    runner scale set.

    Absent (or empty) keeps the name Hyperfluid derives, `<name>-<digest>`,
    which is unique across the GitHub org by construction. Setting it
    trades that for a name you choose (`ubuntu-latest`,
    `hyperfluid-linux-l`, …); the request is rejected with a 409 if another
    pool on the same GitHub target and runner group already claims it."""
