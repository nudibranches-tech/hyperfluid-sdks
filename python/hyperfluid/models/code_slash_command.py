# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_command_kind import CodeCommandKind


@dataclasses.dataclass(kw_only=True)
class CodeSlashCommand(BaseModel):
    """The `CodeSlashCommand` object."""

    kind: CodeCommandKind

    name: str

    source: str
    """Where opencode found it: `command`, `mcp` or `skill`."""

    description: str | None = None
