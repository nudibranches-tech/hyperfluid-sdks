# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .runner_flavor_dto import RunnerFlavorDto, RunnerFlavorDtoParam
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class UpdateForgejoRunnerRequest(BaseModel):
    """Partial update of a Forgejo runner. Every field is optional; an absent field leaves the current
    value untouched."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET

    labels: list[str] | None | Unset = UNSET
    """Replacement registration labels. An empty list clears them (the runner
    then only accepts jobs without a label constraint)."""

    replicas: int | None | Unset = UNSET
    """New replica count; must be at least 1."""

    runner_image: str | None | Unset = UNSET
    """Replacement runner image. An empty string returns the runner to the platform default."""


class UpdateForgejoRunnerRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateForgejoRunnerRequest` as a dict, keyed by its JSON names: methods take either."""

    egress: WorkloadEgress | WorkloadEgressParam | None

    flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None

    labels: list[str] | None
    """Replacement registration labels. An empty list clears them (the runner
    then only accepts jobs without a label constraint)."""

    replicas: int | None
    """New replica count; must be at least 1."""

    runner_image: str | None
    """Replacement runner image. An empty string returns the runner to the platform default."""
