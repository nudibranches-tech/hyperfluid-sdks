# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CanonicalRefs(BaseModel):
    """The `CanonicalRefs` object."""

    attack_class: str

    boundary: str

    subsystem: str

    surface: str

    lifecycle: str | None = None
