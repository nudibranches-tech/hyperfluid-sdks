# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PageRender(BaseModel):
    """The render of a crawled page: `GET …/builds/{build_id}/renders/{screen}/default/{width}.png`."""

    build_id: UUID

    screen: str
    """The page's slot in the crawl (`p01`), the render's screen."""

    width: int

    dom_hash: str | None = None
