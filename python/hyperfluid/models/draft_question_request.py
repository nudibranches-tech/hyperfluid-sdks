# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .draft_spec import DraftSpec, DraftSpecParam


@dataclasses.dataclass(kw_only=True)
class DraftQuestionRequest(BaseModel):
    """ "Is the barcode scanner supported?", asked in the workshop."""

    question: str
    """Their question (at most 1000 characters)."""

    sentence: str
    """What the person needs, in their words (at most 4000 characters)."""

    current: DraftSpec | DraftSpecParam | None | Unset = UNSET


class _DraftQuestionRequestParamRequired(t.TypedDict):
    question: str
    """Their question (at most 1000 characters)."""

    sentence: str
    """What the person needs, in their words (at most 4000 characters)."""


class DraftQuestionRequestParam(_DraftQuestionRequestParamRequired, total=False):
    """The JSON of :class:`DraftQuestionRequest` as a dict, keyed by its JSON names: methods take either."""

    current: DraftSpec | DraftSpecParam | None
