# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_kind import WorkloadKind


@dataclasses.dataclass(kw_only=True)
class RestartRow(BaseModel):
    """The `RestartRow` object."""

    container: str

    kind: WorkloadKind

    name: str

    namespace: str

    pod: str

    restart_count: int

    exit_code: int | None = None

    finished_at: datetime | None = None

    last_termination_reason: str | None = None

    restarts_1h: int | None = None

    restarts_24h: int | None = None

    waiting_reason: str | None = None
