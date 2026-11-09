# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .runner_flavor_dto import RunnerFlavorDto, RunnerFlavorDtoParam


@dataclasses.dataclass(kw_only=True)
class UpdateForgejoRunnerRequest(BaseModel):
    """Partial update of a `ForgejoRunner` CR. Every field is optional; an absent
    field leaves the current value untouched."""

    allowlists: list[str] | None | Unset = UNSET
    """Replacement allow-list references. An empty list detaches them all."""

    extra_egress_fqdns: list[str] | None | Unset = UNSET
    """Replacement extra egress FQDNs. The platform registry host the console
    injected at creation is always kept, so an empty list leaves only that."""

    flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None | Unset = UNSET

    labels: list[str] | None | Unset = UNSET
    """Replacement registration labels. An empty list clears them (the runner
    then only accepts jobs without a label constraint)."""

    replicas: int | None | Unset = UNSET
    """New replica count; must be at least 1."""

    runner_image: str | None | Unset = UNSET
    """Replacement runner image. An empty string returns the runner to the
    platform default, which is resolved at reconcile time."""


class UpdateForgejoRunnerRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateForgejoRunnerRequest` as a dict, keyed by its JSON names: methods take either."""

    allowlists: list[str] | None
    """Replacement allow-list references. An empty list detaches them all."""

    extra_egress_fqdns: list[str] | None
    """Replacement extra egress FQDNs. The platform registry host the console
    injected at creation is always kept, so an empty list leaves only that."""

    flavor: RunnerFlavorDto | RunnerFlavorDtoParam | None

    labels: list[str] | None
    """Replacement registration labels. An empty list clears them (the runner
    then only accepts jobs without a label constraint)."""

    replicas: int | None
    """New replica count; must be at least 1."""

    runner_image: str | None
    """Replacement runner image. An empty string returns the runner to the
    platform default, which is resolved at reconcile time."""
