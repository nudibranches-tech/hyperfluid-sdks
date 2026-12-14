# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SkillFileDto(BaseModel):
    """A supporting file of a skill, such as `resources/container_app.md`. It lands
    next to `SKILL.md` in the skill directory inside the workstation."""

    content: str
    """The file's text, at most 48 KiB."""

    path: str
    """Path relative to the skill directory: at most 3 `/`-separated segments,
    each starting and ending with a letter or digit and made of letters,
    digits, `.`, `_` and `-` (no `__`). `SKILL.md` is reserved."""


class SkillFileDtoParam(t.TypedDict):
    """The JSON of :class:`SkillFileDto` as a dict, keyed by its JSON names: methods take either."""

    content: str
    """The file's text, at most 48 KiB."""

    path: str
    """Path relative to the skill directory: at most 3 `/`-separated segments,
    each starting and ending with a letter or digit and made of letters,
    digits, `.`, `_` and `-` (no `__`). `SKILL.md` is reserved."""
