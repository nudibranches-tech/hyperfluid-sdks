# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LogSourceDto(BaseModel):
    """A (pod, container) log source in scope, with a hit count — powers the logs
    explorer's source dropdown (ADR-0020). Independent of the active
    search/level/source filters so the dropdown stays stable."""

    hits: int

    container: str | None = None

    pod: str | None = None
