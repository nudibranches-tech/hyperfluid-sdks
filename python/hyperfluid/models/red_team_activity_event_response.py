# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamActivityEventResponse(BaseModel):
    """One tool call of an audit agent. Tokens only: an agent label of the
    runner's (`coordinator`, `agent-<n>`), a tool, and what it worked on (a path
    in the audited repository, or under `out/`, `prior/`, `skill/`; a search
    pattern; the kind of agent a `task` delegated to). Never the model's prose.
    Render it as text."""

    agent: str

    at: datetime

    tool: str
    """`read`, `grep`, `glob`, `list`, `task`, `write`, `edit`, `todowrite`
    or `hf_validate`."""

    target: str | None = None
