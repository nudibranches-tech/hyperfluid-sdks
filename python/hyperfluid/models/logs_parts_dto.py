# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .part_status import PartStatus


@dataclasses.dataclass(kw_only=True)
class LogsPartsDto(BaseModel):
    """Which parts of a logs answer were computed (ADR-0064 §4.1). A part that is
    `skipped`, `failed`, `timeout` or `busy` is empty on purpose: the status is
    what tells "nothing matched" from "not answered"."""

    entries: PartStatus

    histogram: PartStatus

    sources: PartStatus
