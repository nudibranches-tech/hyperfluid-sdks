# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .atlas_assistant_source import AtlasAssistantSource
    from .atlas_assistant_status import AtlasAssistantStatus


@dataclasses.dataclass(kw_only=True)
class AtlasAssistantResponse(BaseModel):
    """The `AtlasAssistantResponse` object."""

    answer: str

    sources: list[AtlasAssistantSource]

    status: AtlasAssistantStatus

    model: str | None = None
