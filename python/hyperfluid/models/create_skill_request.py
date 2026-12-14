# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .skill_file_dto import SkillFileDto, SkillFileDtoParam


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

    files: t.Sequence[SkillFileDto | SkillFileDtoParam] | None = None
    """Supporting files created with the skill. Defaults to none."""


class _CreateSkillRequestParamRequired(t.TypedDict):
    content: str
    """Markdown body, without YAML front matter."""

    name: str
    """Slug, same rules as a registry name."""


class CreateSkillRequestParam(_CreateSkillRequestParamRequired, total=False):
    """The JSON of :class:`CreateSkillRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """One-line summary. The operator puts it in the rendered front matter, so
    it is what an agent reads when deciding whether to load the skill."""

    files: t.Sequence[SkillFileDto | SkillFileDtoParam]
    """Supporting files created with the skill. Defaults to none."""
