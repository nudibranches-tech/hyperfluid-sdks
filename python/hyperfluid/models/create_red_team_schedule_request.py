# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .red_team_profile import RedTeamProfile, RedTeamProfileLiteral


@dataclasses.dataclass(kw_only=True)
class CreateRedTeamScheduleRequest(BaseModel):
    """`POST …/schedules`. The caller becomes the schedule's owner: its runs are
    attributed to them, and it stops when they lose `red_team:manage`."""

    cron: str
    """Five fields (minute hour day-of-month month day-of-week, Sunday 0) or
    `@hourly`, `@daily`, `@weekly`, `@monthly`; at most once an hour. UTC."""

    profile: RedTeamProfile | RedTeamProfileLiteral

    repository_id: UUID

    budget: int | None | Unset = UNSET
    """Agent invocations per run. Absent: the profile's default, resolved
    when each run is reconciled."""

    model: str | None | Unset = UNSET
    """The model each run requests, one the `red_team_allowed_models` rule
    lists (checked now and at every fire). Absent: the platform default,
    resolved when each run is reconciled."""

    scope_paths: list[str] | None | Unset = UNSET


class _CreateRedTeamScheduleRequestParamRequired(t.TypedDict):
    cron: str
    """Five fields (minute hour day-of-month month day-of-week, Sunday 0) or
    `@hourly`, `@daily`, `@weekly`, `@monthly`; at most once an hour. UTC."""

    profile: RedTeamProfile | RedTeamProfileLiteral

    repository_id: UUID


class CreateRedTeamScheduleRequestParam(
    _CreateRedTeamScheduleRequestParamRequired, total=False
):
    """The JSON of :class:`CreateRedTeamScheduleRequest` as a dict, keyed by its JSON names: methods take either."""

    budget: int | None
    """Agent invocations per run. Absent: the profile's default, resolved
    when each run is reconciled."""

    model: str | None
    """The model each run requests, one the `red_team_allowed_models` rule
    lists (checked now and at every fire). Absent: the platform default,
    resolved when each run is reconciled."""

    scope_paths: list[str] | None
