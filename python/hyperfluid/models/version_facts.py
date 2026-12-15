# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .model_fact import ModelFact
    from .resource_fact import ResourceFact


@dataclasses.dataclass(kw_only=True)
class VersionFacts(BaseModel):
    """What one version of an app touches, as the rules read it."""

    models: list[ModelFact]

    monthly_credits: int
    """The monthly ceiling of the app's model keys in Production, in credits (rounded up): the
    only cost the platform knows of an app before it runs."""

    resources: list[ResourceFact]

    exposed: list[str] | None = None
    """The parts exposed on their public route, as the deploy wires them (`wiring.expose`): the
    `web` parts of the version's `yggdrasil.yaml`. Reachable from outside the organization."""
