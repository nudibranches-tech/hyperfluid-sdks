# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .transition import Transition, TransitionParam


@dataclasses.dataclass(kw_only=True)
class StateMachine(BaseModel):
    """The `StateMachine` object."""

    entity: str

    id: str

    initial: str

    states: list[str]

    transitions: list[Transition]


class StateMachineParam(t.TypedDict):
    """The JSON of :class:`StateMachine` as a dict, keyed by its JSON names: methods take either."""

    entity: str

    id: str

    initial: str

    states: list[str]

    transitions: t.Sequence[Transition | TransitionParam]
