# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdFieldChange(BaseModel):
    """One field that differs between the live resource and Git."""

    path_segments: list[str]
    """Sanitized path segments (at most 100 characters, 32 deep), never a
    joined string."""

    desired: str | None = None

    live: str | None = None
    """Only for Hyperfluid kinds; at most 200 characters."""
