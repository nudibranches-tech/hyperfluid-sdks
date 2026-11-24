# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamSettingsResponse(BaseModel):
    """What decides the model of an environment's audits."""

    external_models: list[str]
    """The models the organization's `red_team_allowed_models` rule lets an
    audit reach outside the cluster. Any other model is only reached
    while it is served in the cluster."""

    default_model: str | None = None
    """The model this environment's audits use when a run names none.
    Absent: the platform default applies."""

    platform_default_model: str | None = None
    """The platform's default model. Absent: the platform sets none, so an
    audit needs a model from the environment or from the run itself."""

    updated_at: datetime | None = None
    """When the environment's model was last set or cleared."""
