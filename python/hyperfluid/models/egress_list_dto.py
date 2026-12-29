# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_attacher_dto import EgressAttacherDto
    from .egress_item_dto import EgressItemDto


@dataclasses.dataclass(kw_only=True)
class EgressListDto(BaseModel):
    """The `EgressListDto` object."""

    attached_by: list[EgressAttacherDto]

    inherit: bool

    items: list[EgressItemDto]

    name: str

    resource_version: str
    """The version the list was read at (opaque; moves only when its items
    or texts change). Give it back as `resource_version` on a whole-list
    update to refuse overwriting a newer list."""

    created_at: str | None = None

    description: str | None = None

    display_name: str | None = None
