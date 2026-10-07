# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .github_runner_egress_mode_dto import GithubRunnerEgressModeDto
    from .github_runner_scope import GithubRunnerScope
    from .runner_flavor_dto import RunnerFlavorDto


@dataclasses.dataclass(kw_only=True)
class UpdateGithubRunnerRequest(BaseModel):
    """Request body for editing a `GithubRunner` pool in place.

    **Every field is optional and absent means unchanged** — this is a partial
    update, applied to the live CR spec as a JSON merge patch, not a replace.
    A field that is present is validated exactly as it would be on create, and
    the *merged* result is re-checked against every create-time rule (sizing
    ceiling, `min <= max`, image shape, FQDN sanitation, connection exists).

    [`scope`](Self::scope) is accepted only so a scope change can be refused
    with an explanation: the scope is what the runner scale set is registered
    under on GitHub, and moving it means deregistering and re-registering —
    delete and recreate the pool instead."""

    connection: str | None | Unset = UNSET
    """Move the pool to a different `GithubConnection` — the leaf name, same
    value `CreateGithubRunnerRequest.connection` takes. Used to swap in a
    rotated credential without deregistering the scale set. The new
    connection must point at the same GitHub host as the current one."""

    egress_mode: GithubRunnerEgressModeDto | None | Unset = UNSET

    extra_egress_fqdns: list[str] | None | Unset = UNSET
    """Replacement egress allow-list (it replaces the previous one wholesale,
    it is not merged entry by entry). Send `[]` to keep only the built-in
    GitHub Actions preset. Entries are `host` (443/TCP) or `host:port`."""

    flavor: RunnerFlavorDto | None | Unset = UNSET

    max_runners: int | None | Unset = UNSET
    """New concurrency ceiling. Live resize, same as `min_runners`."""

    min_runners: int | None | Unset = UNSET
    """New warm-runner floor. Live resize — ARC changes the target without
    recreating pods."""

    runner_group: str | None | Unset = UNSET
    """New GitHub runner group (org scope only). Send `""` to fall back to
    GitHub's default group."""

    runner_image: str | None | Unset = UNSET
    """New runner container image. Rolls the runner template, same as
    `flavor`. Send `""` to go back to the platform-pinned default."""

    runs_on: str | None | Unset = UNSET
    """New `runs-on:` name. Send `""` to go back to the name Hyperfluid
    derives from the pool name.

    Unlike every other field here this one is **not** transparent to
    running workflows: the scale set is deregistered and registered again
    under the new name, so a workflow still saying `runs-on: <old name>`
    queues until it is edited.

    It is also the only edit with downtime. GitHub will not move a
    registration's runner label in place, so the `AutoscalingRunnerSet` is
    deleted and re-applied (under its unchanged Kubernetes name). ARC
    drains in-flight runners first — no job is killed — but the pool
    accepts nothing until the new registration is live. `status.message`
    names the old value to keep using meanwhile."""

    scope: GithubRunnerScope | None | Unset = UNSET
