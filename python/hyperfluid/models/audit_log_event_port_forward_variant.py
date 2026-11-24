# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .port_forward_log import PortForwardLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventPortForwardVariant(BaseModel):
    """A port-forward session (ADR-0062) was opened, is still open (a periodic
    `active` row with the bytes so far), or closed. Generic across the kinds
    a tunnel can reach (`target_kind`); the console writes every row from
    its session table, and a session whose relay vanished is closed `lost`."""

    data: PortForwardLog

    type: t.Literal["port_forward"] = "port_forward"
