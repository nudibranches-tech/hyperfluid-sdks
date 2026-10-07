# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WorkstationTerminalCommandLog(BaseModel):
    """Audit payload for one command line submitted in a workstation terminal.

    METADATA ONLY, and that is a deliberate contract rather than a limitation
    to be lifted quietly. There is no field for the command text, so no defect
    in the capture path can put a password into an audit record. See
    `domain::workstation_audit::terminal_capture` for why the previous,
    content-carrying design was withdrawn, and ADR-0045 D2 for the shell-hook
    mechanism that is the supported route to content.

    What a reviewer gets: who was at a terminal, when, in which session, and at
    what volume. What they do not get: what was run. Do not describe this event
    as a command history."""

    approximate: bool
    """The counter met something it does not model (history recall, tab
    completion, an unmodelled control sequence), so `visible_len` may not
    describe what the shell actually ran."""

    connection_id: UUID
    """The terminal WebSocket this line arrived on. See [`Self::sequence`]."""

    resource_id: str
    """See [`WorkstationAgentRequestLog::resource_id`]."""

    sequence: int
    """Position of this line within one WebSocket connection, from 1.

    Scoped to `connection_id`, not to the tmux session: a tmux session
    outlives its sockets, so a sequence restarting at 1 is a reconnect and
    not a gap. Without the pair, a reviewer cannot tell those apart."""

    visible_len: int
    """Characters submitted on the line."""

    workstation_id: UUID

    workstation_name: str

    agent_cli: str | None = None
    """Agent CLI the terminal was launched with (`claude`), when it is an
    agent terminal rather than a shell."""

    tmux_session: str | None = None
    """tmux session the line was typed into; `None` for a plain login shell."""
