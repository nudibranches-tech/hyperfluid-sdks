# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .red_team_profile import RedTeamProfile, RedTeamProfileLiteral
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class StartRedTeamRunRequest(BaseModel):
    """`POST /runs`. `budget` and `model` take the platform default when absent."""

    profile: RedTeamProfile | RedTeamProfileLiteral

    repository_id: UUID

    budget: int | None | Unset = UNSET
    """Agent invocations. Absent: the profile's default."""

    diff_base: str | None | Unset = UNSET

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    model: str | None | Unset = UNSET
    """The model the audit runs on. Absent: the environment's audit model,
    else the platform default. A model the `red_team_allowed_models` rule
    does not list is reached only while it is served in the cluster."""

    ref: str | None | Unset = UNSET
    """A branch, tag or commit other than the tracked ref; needs the
    `red_team_branch_runs` rule. Absent: the tracked ref."""

    scope_paths: list[str] | None | Unset = UNSET


class _StartRedTeamRunRequestParamRequired(t.TypedDict):
    profile: RedTeamProfile | RedTeamProfileLiteral

    repository_id: UUID


class StartRedTeamRunRequestParam(_StartRedTeamRunRequestParamRequired, total=False):
    """The JSON of :class:`StartRedTeamRunRequest` as a dict, keyed by its JSON names: methods take either."""

    budget: int | None
    """Agent invocations. Absent: the profile's default."""

    diff_base: str | None

    egress: WorkloadEgress | WorkloadEgressParam | None

    model: str | None
    """The model the audit runs on. Absent: the environment's audit model,
    else the platform default. A model the `red_team_allowed_models` rule
    does not list is reached only while it is served in the cluster."""

    ref: str | None
    """A branch, tag or commit other than the tracked ref; needs the
    `red_team_branch_runs` rule. Absent: the tracked ref."""

    scope_paths: list[str] | None
