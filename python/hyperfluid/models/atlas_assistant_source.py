# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AtlasAssistantSource(BaseModel):
    """The `AtlasAssistantSource` object."""

    document_id: str

    excerpt: str

    section_id: str

    title: str
