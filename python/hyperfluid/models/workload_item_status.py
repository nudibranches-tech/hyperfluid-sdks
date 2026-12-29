# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .item_status import ItemStatus


@dataclasses.dataclass(kw_only=True)
class WorkloadItemStatus(BaseModel):
    """The `WorkloadItemStatus` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "held_by_environment": "heldByEnvironment",
        "list_": "list",
    }

    destination: str

    held_by_environment: bool

    key: str

    list_: str
    """List name, or "(environment)" for what the environment applies."""

    status: ItemStatus
