# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .preview_posture import PreviewPosture


@dataclasses.dataclass(kw_only=True)
class DevWorkstationAuditStatus(BaseModel):
    """What this workstation's user is told. Carries no transcript content: a
    notice is not a read of the record."""

    agent_requests_recorded: bool
    """Requests sent to the agent are recorded."""

    file_access_recorded: bool
    """The IDE's file operations (read, write, upload, download, move, delete,
    search) are recorded as metadata: who touched which path, how many
    bytes, never the content."""

    preview_posture: PreviewPosture

    recording: bool
    """Is anything at all being recorded on this workstation?"""

    terminal_commands_recorded: bool
    """Command lines submitted in a terminal are recorded."""

    retention_days: int | None = None
    """Days a record is kept. `None` when nothing is being recorded."""
