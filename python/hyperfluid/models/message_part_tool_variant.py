# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MessagePartToolVariant(BaseModel):
    """A tool invocation: read / edit / write / bash / grep / glob / list / ..."""

    input: dict[str, t.Any]
    """Tool input args, verbatim (e.g. `{ "filePath": "src/main.rs" }`)."""

    kind: t.Literal["tool"] = "tool"

    output: str
    """Tool output text, truncated to keep payloads sane."""

    status: str
    """pending | running | completed | error"""

    title: str
    """Human title opencode renders (e.g. "Read README.md")."""

    tool: str
    """Tool name (e.g. "read", "edit", "bash")."""

    call_id: str | None = None
    """opencode tool-call id (`call_...`, `part.callID`). Lets a pending
    interactive request (e.g. the `question` tool) be matched back to
    the message part it came from, so the UI can render the prompt
    inline in the thread."""

    id: str | None = None
    """opencode part id (`prt_...`); see `Text::id`."""
