# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SystemOneQuestionChoiceVariant(BaseModel):
    """The `SystemOneQuestionChoiceVariant` object."""

    type: t.Literal["choice"] = "choice"

    criteria: dict[str, t.Any] | None = None
    """Choice name → description of when it applies (`null`: the name alone)."""

    instructions: t.Any = None


class _SystemOneQuestionChoiceVariantParamRequired(t.TypedDict):
    type: t.Literal["choice"]


class SystemOneQuestionChoiceVariantParam(
    _SystemOneQuestionChoiceVariantParamRequired, total=False
):
    """The JSON of :class:`SystemOneQuestionChoiceVariant` as a dict, keyed by its JSON names: methods take either."""

    criteria: dict[str, t.Any]
    """Choice name → description of when it applies (`null`: the name alone)."""

    instructions: t.Any
