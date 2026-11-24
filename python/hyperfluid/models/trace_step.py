# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .trace_kind import TraceKind


@dataclasses.dataclass(kw_only=True)
class TraceStep(BaseModel):
    """The `TraceStep` object."""

    description: str

    file: str

    kind: TraceKind

    line: int

    scope: str
