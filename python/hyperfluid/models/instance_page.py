# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .object_instance import ObjectInstance


@dataclasses.dataclass(kw_only=True)
class InstancePage(BaseModel):
    """A page of instances plus the cursor echoed back and whether more rows exist."""

    has_more: bool
    """`true` when the backing table has at least one more row past this page
    (computed by over-fetching one row, so it needs no `COUNT(*)`)."""

    instances: list[ObjectInstance]

    limit: int

    object_type_id: UUID

    offset: int
