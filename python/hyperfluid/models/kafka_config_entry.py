# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaConfigEntry(BaseModel):
    """The `KafkaConfigEntry` object."""

    name: str

    read_only: bool

    sensitive: bool

    source: str

    value: str | None = None
    """Absent for a sensitive entry."""
