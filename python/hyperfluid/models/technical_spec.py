# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decision import Decision
    from .entity import Entity
    from .hook import Hook
    from .interface import Interface
    from .state_machine import StateMachine


@dataclasses.dataclass(kw_only=True)
class TechnicalSpec(BaseModel):
    """The `TechnicalSpec` object."""

    decisions: list[Decision] | None = None

    entities: list[Entity] | None = None

    hooks: list[Hook] | None = None

    interfaces: list[Interface] | None = None

    state_machines: list[StateMachine] | None = None
