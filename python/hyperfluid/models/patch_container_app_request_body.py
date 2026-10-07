# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PatchContainerAppRequestBody(BaseModel):
    """PATCH body for updating a container app's display metadata.

    All fields are optional; omitting a field leaves the stored value unchanged.
    To explicitly clear `description`, pass `"description": null`."""

    description: str | None | Unset = UNSET
    """Optional free-text description. Pass `null` to clear an existing description."""

    name: str | None | Unset = UNSET
    """Human-readable display name. Must not be empty when provided."""

    tags: list[str] | None | Unset = UNSET
    """Replacement tag list. Pass an empty array to clear all tags."""
