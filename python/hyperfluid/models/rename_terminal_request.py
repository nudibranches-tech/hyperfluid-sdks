# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RenameTerminalRequest(BaseModel):
    """The `RenameTerminalRequest` object."""

    name: str
    """New tmux session name. Must match the same charset as creation
    (`[A-Za-z0-9_-]`, max 64); the server re-sanitizes regardless."""
