# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SystemOneQuestionScoreVariant(BaseModel):
    """The `SystemOneQuestionScoreVariant` object."""

    type: t.Literal["score"] = "score"

    criteria: list[t.Any] | None = None
    """Rubric levels, lowest first: a level's position is its score."""

    instructions: t.Any = None


class _SystemOneQuestionScoreVariantParamRequired(t.TypedDict):
    type: t.Literal["score"]


class SystemOneQuestionScoreVariantParam(
    _SystemOneQuestionScoreVariantParamRequired, total=False
):
    """The JSON of :class:`SystemOneQuestionScoreVariant` as a dict, keyed by its JSON names: methods take either."""

    criteria: list[t.Any]
    """Rubric levels, lowest first: a level's position is its score."""

    instructions: t.Any
