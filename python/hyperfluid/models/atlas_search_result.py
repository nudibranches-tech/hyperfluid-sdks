# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AtlasSearchResult(BaseModel):
    """The `AtlasSearchResult` object."""

    doc_id: str

    excerpt: str

    kind: str

    locale: str

    score: int

    section_id: str

    summary: str

    title: str
