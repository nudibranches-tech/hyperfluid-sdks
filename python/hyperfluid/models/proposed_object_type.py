# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .proposed_property import ProposedProperty


@dataclasses.dataclass(kw_only=True)
class ProposedObjectType(BaseModel):
    """One proposed [`ObjectType`], ungrounded (no `id`/`organization_id` — those
    only exist once `apply_proposal` persists it)."""

    api_name: str

    backing_table: str

    display_name: str

    primary_key_column: str

    properties: list[ProposedProperty]

    description: str | None | Unset = UNSET

    plural_display_name: str | None | Unset = UNSET
