# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workstation_terminal_command_log import WorkstationTerminalCommandLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventWorkstationTerminalCommandVariant(BaseModel):
    """A command line submitted in a dev workstation terminal. Same audience
    and same exclusion as [`Self::WorkstationAgentRequest`]."""

    data: WorkstationTerminalCommandLog

    type: t.Literal["workstation_terminal_command"] = "workstation_terminal_command"
