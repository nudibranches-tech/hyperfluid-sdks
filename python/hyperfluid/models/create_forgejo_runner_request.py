# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .runner_flavor_dto import RunnerFlavorDto, RunnerFlavorDtoParam
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class CreateForgejoRunnerRequest(BaseModel):
    """Request body for creating a Forgejo runner."""

    name: str
    """Runner name, a valid DNS-1123 label:
    lowercase alphanumeric characters and hyphens only, 1–63 chars,
    cannot start or end with a hyphen."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET

    labels: list[str] | None | Unset = UNSET
    """Forgejo runner labels assigned during registration
    (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:`
    tags the runner accepts."""

    replicas: int | None | Unset = UNSET
    """Number of runner pod replicas. Defaults to 1."""

    runner_image: str | None | Unset = UNSET
    """Runner container image. Defaults to the pinned Forgejo runner release.
    Override to pin a different tag or use a custom image compatible with the Forgejo runner binary CLI."""


class _CreateForgejoRunnerRequestParamRequired(t.TypedDict):
    name: str
    """Runner name, a valid DNS-1123 label:
    lowercase alphanumeric characters and hyphens only, 1–63 chars,
    cannot start or end with a hyphen."""


class CreateForgejoRunnerRequestParam(
    _CreateForgejoRunnerRequestParamRequired, total=False
):
    """The JSON of :class:`CreateForgejoRunnerRequest` as a dict, keyed by its JSON names: methods take either."""

    egress: WorkloadEgress | WorkloadEgressParam | None

    flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None

    labels: list[str] | None
    """Forgejo runner labels assigned during registration
    (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:`
    tags the runner accepts."""

    replicas: int | None
    """Number of runner pod replicas. Defaults to 1."""

    runner_image: str | None
    """Runner container image. Defaults to the pinned Forgejo runner release.
    Override to pin a different tag or use a custom image compatible with the Forgejo runner binary CLI."""
