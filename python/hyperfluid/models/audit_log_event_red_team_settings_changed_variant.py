# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_settings_changed_log import RedTeamSettingsChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventRedTeamSettingsChangedVariant(BaseModel):
    """The `AuditLogEventRedTeamSettingsChangedVariant` object."""

    data: RedTeamSettingsChangedLog

    type: t.Literal["red_team_settings_changed"] = "red_team_settings_changed"
