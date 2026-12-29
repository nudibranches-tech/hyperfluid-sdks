# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_item_dto import EgressItemDto


@dataclasses.dataclass(kw_only=True)
class EgressReviewItemDto(BaseModel):
    """The `EgressReviewItemDto` object."""

    harbor_id: str

    harbor_slug: str

    item: EgressItemDto

    list_name: str

    author_hint: str | None = None
