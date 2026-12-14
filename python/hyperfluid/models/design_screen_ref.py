# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DesignScreenRef(BaseModel):
    """A Screen as a row of Change › Design names it."""

    id: str

    key: str

    title: str

    feature: str | None = None
