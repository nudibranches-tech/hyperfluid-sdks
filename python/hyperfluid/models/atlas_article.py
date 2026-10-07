# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .atlas_article_summary import AtlasArticleSummary


@dataclasses.dataclass(kw_only=True)
class AtlasArticle(BaseModel):
    """The `AtlasArticle` object."""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("atlas_article_summary",)

    atlas_article_summary: AtlasArticleSummary

    markdown: str
