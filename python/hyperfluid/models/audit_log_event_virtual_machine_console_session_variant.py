# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_machine_console_session_log import VirtualMachineConsoleSessionLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventVirtualMachineConsoleSessionVariant(BaseModel):
    """A browser console session (VNC or serial) on a virtual machine was
    opened or closed. Recorded at both ends so a session's duration and the
    reason it ended are on the ledger."""

    data: VirtualMachineConsoleSessionLog

    type: t.Literal["virtual_machine_console_session"] = (
        "virtual_machine_console_session"
    )
