# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .saved_product_draft import SavedProductDraft


@dataclasses.dataclass(kw_only=True)
class ProductDraftSlot(BaseModel):
    """The caller's newest draft in progress in this catalog, when they have one (the routes without
    an id, kept for a console that still calls them)."""

    draft: SavedProductDraft | None = None
