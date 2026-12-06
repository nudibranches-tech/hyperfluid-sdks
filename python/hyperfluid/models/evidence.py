# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .evidence_link import EvidenceLink


@dataclasses.dataclass(kw_only=True)
class Evidence(BaseModel):
    """The `Evidence` object."""

    link: EvidenceLink

    n: int

    statement: str
    """At most 200 characters."""

    step: int

    at: datetime | None = None
