# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .noul_criteria import NoulCriteria, NoulCriteriaParam


@dataclasses.dataclass(kw_only=True)
class SystemOneQuestionNoulVariant(BaseModel):
    """The `SystemOneQuestionNoulVariant` object."""

    type: t.Literal["noul"] = "noul"

    criteria: NoulCriteria | None = None

    instructions: t.Any = None


class _SystemOneQuestionNoulVariantParamRequired(t.TypedDict):
    type: t.Literal["noul"]


class SystemOneQuestionNoulVariantParam(
    _SystemOneQuestionNoulVariantParamRequired, total=False
):
    """The JSON of :class:`SystemOneQuestionNoulVariant` as a dict, keyed by its JSON names: methods take either."""

    criteria: NoulCriteria | NoulCriteriaParam | None

    instructions: t.Any
