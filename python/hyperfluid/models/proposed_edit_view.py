# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .item_delta import ItemDelta
    from .item_edit import ItemEdit


@dataclasses.dataclass(kw_only=True)
class ProposedEditView(BaseModel):
    """The `ProposedEditView` object."""

    edit: ItemEdit

    id: str

    delta: ItemDelta | None = None
