# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PatchAppInstanceRequestBody(BaseModel):
    """PATCH body for updating an app instance's DB-only metadata. Does NOT touch
    the CRD — use `PATCH .../crd` for spec changes (parameters)."""

    description: str | None | Unset = UNSET
    """Optional free-text description. Pass `null` to clear an existing description."""

    tags: list[str] | None | Unset = UNSET
    """Replacement tag list. Pass an empty array to clear all tags."""
