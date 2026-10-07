# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .atlas_article_summary import AtlasArticleSummary
    from .atlas_persona import AtlasPersona


@dataclasses.dataclass(kw_only=True)
class AtlasManifest(BaseModel):
    """The `AtlasManifest` object."""

    articles: list[AtlasArticleSummary]

    personas: list[AtlasPersona]

    schema_version: int

    version: str
