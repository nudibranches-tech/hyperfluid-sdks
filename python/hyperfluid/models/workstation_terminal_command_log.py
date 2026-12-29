# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WorkstationTerminalCommandLog(BaseModel):
    """Audit payload for one command line submitted in a workstation terminal."""

    approximate: bool
    """The counter met something it does not model (history recall, tab
    completion, an unmodelled control sequence), so `visible_len` may not
    describe what the shell actually ran."""

    connection_id: UUID
    """The terminal WebSocket this line arrived on. See `sequence`."""

    resource_id: str
    """Id of the workstation."""

    sequence: int
    """Position of this line within one WebSocket connection, from 1."""

    visible_len: int
    """Characters submitted on the line."""

    workstation_id: UUID

    workstation_name: str

    agent_cli: str | None = None
    """Agent CLI the terminal was launched with (`claude`), when it is an
    agent terminal rather than a shell."""

    tmux_session: str | None = None
    """tmux session the line was typed into; absent for a plain login shell."""
