# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LogEntryDto(BaseModel):
    """The `LogEntryDto` object."""

    message: str

    ts: str
    """RFC3339 timestamp."""

    container: str | None = None

    namespace: str | None = None

    pod: str | None = None

    stream: str | None = None
    """`stdout` | `stderr`."""
