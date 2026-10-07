# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .atlas_localized_text import AtlasLocalizedText


@dataclasses.dataclass(kw_only=True)
class AtlasPersona(BaseModel):
    """The `AtlasPersona` object."""

    id: str

    label: AtlasLocalizedText

    summary: AtlasLocalizedText
