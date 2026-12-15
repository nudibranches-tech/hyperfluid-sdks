# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .run_commits import RunCommits
    from .run_error import RunError
    from .run_stage import RunStage
    from .run_step import RunStep
    from .transcript_meta import TranscriptMeta
    from .ygg_run_status import YggRunStatus


@dataclasses.dataclass(kw_only=True)
class RunView(BaseModel):
    """A run as the Change and the Timeline show it."""

    attempt: int

    change_id: UUID

    created_at: datetime

    id: UUID

    nothing_to_change: bool
    """The run succeeded without sending code: the agent found that the code already does what
    its Tasks ask, and says why in `summary`. Its Tasks are done."""

    owner_id: UUID
    """The person the run acts for, and who pressed Build."""

    rebased_over: int
    """The person's Spec edits the agent rebased over before it pushed."""

    status: YggRunStatus

    steps: list[RunStep]
    """From the agent's own todo list: "Writing code (k of n steps)"."""

    task_keys: list[str]
    """The Tasks the run carries, by key."""

    tokens_in: int

    tokens_out: int

    code_session_id: UUID | None = None
    """The Hyperfluid Code session the Builder works in (its id is the run's own): every member of
    the environment who may read Code sessions watches it live, and the run's owner, who owns
    it, may steer it. Absent before the session starts and once it was deleted; the transcript
    of a finished run is its stored snapshot (`GET …/runs/{id}/transcript`)."""

    commits: RunCommits | None = None

    cost_micros: int | None = None
    """What the run cost, in millionths of a US dollar, when the provider says."""

    error: RunError | None = None

    eta_seconds: int | None = None
    """The usual length of the current stage on this product, from its last runs."""

    finished_at: datetime | None = None

    model: str | None = None

    note: str | None = None

    session_id: str | None = None
    """The agent's conversation in that session (opencode's id), while the run is active."""

    stage: RunStage | None = None

    stage_since: datetime | None = None
    """When the current stage began: the elapsed time of the stage."""

    started_at: datetime | None = None

    summary: str | None = None
    """What the agent says it did, and the assumptions it made instead of asking."""

    transcript: TranscriptMeta | None = None

    waiting: str | None = None
    """The run waits for room in this environment: what the scheduler or the owner's cap says, in
    a few words ("0/3 nodes: Insufficient cpu"). Absent while nothing waits."""

    waiting_since: datetime | None = None
    """Since when it waits for room."""
