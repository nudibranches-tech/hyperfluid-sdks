# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .replication_task_response import ReplicationTaskResponse


@dataclasses.dataclass(kw_only=True)
class ReplicationConnectorResponse(BaseModel):
    """One MirrorMaker 2 connector of the replication."""

    name: str

    state: str
    """The Connect state of the connector (`RUNNING`, `FAILED`, ...)."""

    tasks: list[ReplicationTaskResponse]
