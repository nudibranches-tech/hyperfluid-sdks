# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_environment_overview import RedTeamEnvironmentOverview


@dataclasses.dataclass(kw_only=True)
class RedTeamOrganizationOverview(BaseModel):
    """The `RedTeamOrganizationOverview` object."""

    environments: list[RedTeamEnvironmentOverview]
    """One line per environment where the caller holds `red_team:read`."""
