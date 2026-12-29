# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ReplicationTaskResponse(BaseModel):
    """One task of a MirrorMaker 2 connector."""

    id: int

    state: str
    """The Connect state (`RUNNING`, `FAILED`, `PAUSED`, `UNASSIGNED`)."""

    trace: str | None = None
    """The failure trace, redacted by the platform. Null unless the caller holds
    `kafka_hf_replication:update`, and always null in a list."""
