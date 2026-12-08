# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .skill_file_dto import SkillFileDto, SkillFileDtoParam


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

    files: t.Sequence[SkillFileDto | SkillFileDtoParam] | None | Unset = UNSET
    """Absent keeps the stored supporting files. Present REPLACES the whole set
    (an empty list removes them all)."""


class UpdateSkillRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateSkillRequest` as a dict, keyed by its JSON names: methods take either."""

    content: str | None
    """Replaces the body when present. Never cleared: a skill with no body is
    not a skill."""

    description: str | None
    """Empty string clears it."""

    files: t.Sequence[SkillFileDto | SkillFileDtoParam] | None
    """Absent keeps the stored supporting files. Present REPLACES the whole set
    (an empty list removes them all)."""
