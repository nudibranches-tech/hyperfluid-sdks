# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateSkillRequest(BaseModel):
    """Add a skill to a registry."""

    content: str
    """Markdown body, without YAML front matter."""

    name: str
    """Slug, same rules as a registry name."""

    description: str | None | Unset = UNSET
    """One-line summary. The operator puts it in the rendered front matter, so
    it is what an agent reads when deciding whether to load the skill."""
