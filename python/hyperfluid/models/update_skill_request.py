# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateSkillRequest(BaseModel):
    """Patch a skill. `name` is absent by design — it is immutable (it is the
    ConfigMap key and half of the `<registry>--<skill>` identity agents resolve
    skills by)."""

    content: str | None | Unset = UNSET
    """Replaces the body when present. Never cleared: a skill with no body is
    not a skill."""

    description: str | None | Unset = UNSET
    """Empty string clears it."""
