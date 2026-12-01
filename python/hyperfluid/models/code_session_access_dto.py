# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeSessionAccessDto(BaseModel):
    """What the caller may do on this session."""

    can_delete: bool

    can_fork: bool

    can_manage: bool
    """Rename, share, suspend, open a pull request or a terminal."""

    can_prompt: bool
    """Prompt, answer permissions and questions, abort, compact."""

    can_read_transcript: bool
    """Read the conversation, files and changes, and follow the events."""
