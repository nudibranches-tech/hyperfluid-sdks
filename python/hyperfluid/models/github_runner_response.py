# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .github_runner_egress_mode_dto import GithubRunnerEgressModeDto
    from .github_runner_status_response import GithubRunnerStatusResponse
    from .runner_flavor_dto import RunnerFlavorDto
    from .runner_resources_dto import RunnerResourcesDto


@dataclasses.dataclass(kw_only=True)
class GithubRunnerResponse(BaseModel):
    """Response DTO for a `GithubRunner` pool CR, including live status for
    polling in the UI."""

    connection: str
    """Leaf name of the `GithubConnection` backing this pool."""

    egress_mode: GithubRunnerEgressModeDto

    flavor: RunnerFlavorDto

    github_config_url: str
    """GitHub config URL the scale set registers against
    (`https://github.com/<org>` or `https://github.com/<owner>/<repo>`)."""

    harbor_id: UUID

    max_runners: int

    min_runners: int

    name: str
    """CR `metadata.name`. The `runs-on:` target is
    `status.runner_scale_set_name`, which the operator derives from this."""

    organization_id: UUID

    resources: RunnerResourcesDto

    status: GithubRunnerStatusResponse

    extra_egress_fqdns: list[str] | None = None
    """Destinations allowed for this pool ON TOP of the mandatory GitHub
    Actions / registry preset every runner gets — the user-editable half of
    the pool's egress policy.

    Returned so a client can APPEND to it. Without it the only safe edit is
    to replace the whole list, which means the user has to retype every
    entry to add one — and makes the "allow this blocked destination"
    action on the pool's network tab impossible to write correctly.
    `null` when the pool has no extras, which is how it is stored."""

    runner_group: str | None = None

    runner_image: str | None = None

    runs_on: str | None = None
    """The `runs-on:` name this pool was explicitly given, or `null` when it
    uses the derived one. This is the *configured* value — what a form
    should round-trip; the name actually registered with GitHub is
    `status.runner_scale_set_name`, which is set either way and is what a
    workflow must use."""
