# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AtlasAssistantRequest(BaseModel):
    """The `AtlasAssistantRequest` object."""

    question: str

    article_id: str | None | Unset = UNSET

    locale: str | None | Unset = UNSET


class _AtlasAssistantRequestParamRequired(t.TypedDict):
    question: str


class AtlasAssistantRequestParam(_AtlasAssistantRequestParamRequired, total=False):
    """The JSON of :class:`AtlasAssistantRequest` as a dict, keyed by its JSON names: methods take either."""

    article_id: str | None

    locale: str | None
