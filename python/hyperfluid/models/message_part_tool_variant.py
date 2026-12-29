# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MessagePartToolVariant(BaseModel):
    """A tool invocation: read / edit / write / bash / grep / glob / list / ..."""

    input: dict[str, t.Any]
    """Tool input args, verbatim (e.g. `{ "filePath": "src/main.ts" }`)."""

    kind: t.Literal["tool"] = "tool"

    output: str
    """Tool output text, truncated to keep payloads sane."""

    status: str
    """pending | running | completed | error, or `cancelled` for a
    sub-agent or a background command stopped before it ended."""

    title: str
    """Human title opencode renders (e.g. "Read README.md")."""

    tool: str
    """Tool name (e.g. "read", "edit", "bash")."""

    call_id: str | None = None
    """opencode tool-call id (`call_...`, `part.callID`). Lets a pending
    interactive request (e.g. the `question` tool) be matched back to
    the message part it came from, so the UI can render the prompt
    inline in the thread."""

    command_id: str | None = None
    """The background command a shell call started, or was moved to while
    the agent waited for it. Such a call runs until the command ends."""

    duration_ms: int | None = None
    """How long it took, in milliseconds; absent while it runs and on
    engines that do not say."""

    exit_code: int | None = None
    """The exit code of a shell command, once it ended."""

    id: str | None = None
    """Id of the part (`prt_...`)."""

    shell_id: str | None = None
    """The command the agent waits for, on a shell call that runs in the
    foreground: what it has printed so far is read by that id."""

    started_at: str | None = None
    """When a sub-agent or a background command was launched (RFC 3339);
    absent on other calls."""

    subagent_id: str | None = None
    """The agent session a sub-agent works in: its own conversation is
    read by that id. Such a call runs until the sub-agent reports back."""

    summary: str | None = None
    """One line saying what the call does (the command, the file, the
    pattern), for a row's label."""

    tool_kind: str | None = None
    """What the tool does, whatever the engine names it: `shell`, `read`,
    `edit`, `write`, `grep`, `glob`, `fetch`, `search`, `subagent`,
    `question`, `skill`, `execute` or `other`. Absent on engines that
    do not say; the UI then reads `tool`."""
