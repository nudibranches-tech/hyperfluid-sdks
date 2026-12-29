# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_list_action import EgressListAction


@dataclasses.dataclass(kw_only=True)
class EgressListChangedLog(BaseModel):
    """An egress list of an environment was created, edited or deleted."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "list_": "list",
    }

    action: EgressListAction

    harbor_id: UUID

    items: int
    """Items of the list after the change (0 for a deletion)."""

    list_: str
