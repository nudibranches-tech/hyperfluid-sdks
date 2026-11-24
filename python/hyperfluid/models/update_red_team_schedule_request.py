# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .red_team_profile import RedTeamProfile, RedTeamProfileLiteral


@dataclasses.dataclass(kw_only=True)
class UpdateRedTeamScheduleRequest(BaseModel):
    """`PUT …/schedules/{schedule_id}`: the whole definition, replaced."""

    cron: str

    enabled: bool
    """Enabling clears the last refusal and needs the
    `red_team_scheduled_runs` rule."""

    profile: RedTeamProfile | RedTeamProfileLiteral

    budget: int | None | Unset = UNSET

    expected_updated_at: datetime | None | Unset = UNSET
    """The schedule's `updated_at` as the caller read it. When given, the
    replace is refused with 409 if the schedule changed since (a fire
    disabled it or recorded a refusal, another manager edited it), so a
    replace built from an earlier read never silently undoes it. Absent:
    replace whatever is stored."""

    model: str | None | Unset = UNSET
    """Absent: the platform default (a replace, so absent clears a model)."""

    scope_paths: list[str] | None | Unset = UNSET

    take_ownership: bool | None = None
    """Makes the caller the owner: how a manager takes over a schedule whose
    owner lost the permission."""


class _UpdateRedTeamScheduleRequestParamRequired(t.TypedDict):
    cron: str

    enabled: bool
    """Enabling clears the last refusal and needs the
    `red_team_scheduled_runs` rule."""

    profile: RedTeamProfile | RedTeamProfileLiteral


class UpdateRedTeamScheduleRequestParam(
    _UpdateRedTeamScheduleRequestParamRequired, total=False
):
    """The JSON of :class:`UpdateRedTeamScheduleRequest` as a dict, keyed by its JSON names: methods take either."""

    budget: int | None

    expected_updated_at: datetime | None
    """The schedule's `updated_at` as the caller read it. When given, the
    replace is refused with 409 if the schedule changed since (a fire
    disabled it or recorded a refusal, another manager edited it), so a
    replace built from an earlier read never silently undoes it. Absent:
    replace whatever is stored."""

    model: str | None
    """Absent: the platform default (a replace, so absent clears a model)."""

    scope_paths: list[str] | None

    take_ownership: bool
    """Makes the caller the owner: how a manager takes over a schedule whose
    owner lost the permission."""
