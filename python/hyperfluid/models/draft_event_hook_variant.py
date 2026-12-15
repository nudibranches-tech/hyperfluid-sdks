# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edit_op import EditOp


@dataclasses.dataclass(kw_only=True)
class DraftEventHookVariant(BaseModel):
    """Where the code enforces a rule: on create, update or a transition of an entity."""

    capability: str

    entity: str

    id: str

    on: str

    op: EditOp

    rule: str

    type: t.Literal["hook"] = "hook"
