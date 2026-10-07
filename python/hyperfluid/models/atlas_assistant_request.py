# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AtlasAssistantRequest(BaseModel):
    """The `AtlasAssistantRequest` object."""

    question: str

    article_id: str | None | Unset = UNSET

    locale: str | None | Unset = UNSET
