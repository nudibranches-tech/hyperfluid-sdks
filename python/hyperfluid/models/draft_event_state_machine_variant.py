# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edit_op import EditOp
    from .transition import Transition


@dataclasses.dataclass(kw_only=True)
class DraftEventStateMachineVariant(BaseModel):
    """The states the records of an entity go through."""

    capability: str

    entity: str

    id: str

    initial: str

    op: EditOp

    states: list[str]

    transitions: list[Transition]

    type: t.Literal["state_machine"] = "state_machine"
