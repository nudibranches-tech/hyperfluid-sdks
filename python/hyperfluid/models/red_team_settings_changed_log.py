# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamSettingsChangedLog(BaseModel):
    """Audit payload for a change of an environment's Red Team settings."""

    harbor_id: UUID

    default_model: str | None = None
    """The environment's audit model after the change; absent: the platform
    default applies again."""
