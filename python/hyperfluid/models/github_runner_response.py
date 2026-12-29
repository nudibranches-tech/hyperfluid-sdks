# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .github_runner_status_response import GithubRunnerStatusResponse
    from .runner_flavor_dto import RunnerFlavorDto
    from .runner_resources_dto import RunnerResourcesDto
    from .workload_egress import WorkloadEgress


@dataclasses.dataclass(kw_only=True)
class GithubRunnerResponse(BaseModel):
    """A pool of GitHub runners, with its live status."""

    connection: str
    """Leaf name of the `GithubConnection` backing this pool."""

    flavor: RunnerFlavorDto

    github_config_url: str
    """GitHub config URL the scale set registers against
    (`https://github.com/<org>` or `https://github.com/<owner>/<repo>`)."""

    harbor_id: UUID

    max_runners: int

    min_runners: int

    name: str
    """Name of the pool. The `runs-on:` target is `status.runner_scale_set_name`, which the
    platform derives from this."""

    organization_id: UUID

    resources: RunnerResourcesDto

    status: GithubRunnerStatusResponse

    egress: WorkloadEgress | None = None

    runner_group: str | None = None

    runner_image: str | None = None

    runs_on: str | None = None
    """The `runs-on:` name this pool was explicitly given, or `null` when it
    uses the derived one. This is the *configured* value — what a form
    should round-trip; the name actually registered with GitHub is
    `status.runner_scale_set_name`, which is set either way and is what a
    workflow must use."""
