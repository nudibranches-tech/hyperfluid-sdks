# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HarborRef(BaseModel):
    """Reference to the harbor (environment/project) this link belongs to."""

    name: str
    """Name of the harbor."""

    namespace: str | None = None
    """Namespace of the referenced Harbor CR, the organization control plane
    `hf-{org}`. The console always sets it; the operator refuses to reconcile
    a CR without it."""
