# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_entry import AccessEntry, AccessEntryParam
    from .entity import Entity, EntityParam
    from .example import Example, ExampleParam
    from .hook import Hook, HookParam
    from .need import Need, NeedParam
    from .screen import Screen, ScreenParam
    from .state_machine import StateMachine, StateMachineParam
    from .ygg_rule import YggRule, YggRuleParam


@dataclasses.dataclass(kw_only=True)
class DraftCapability(BaseModel):
    """A capability of a drafted Spec: a feature document."""

    slug: str

    title: str

    access: list[AccessEntry] | None = None

    entities: list[Entity] | None = None
    """The data the capability keeps: its entities with their fields."""

    example_titles: dict[str, str] | None = None
    """Example titles, by example id."""

    examples: list[Example] | None = None

    hooks: list[Hook] | None = None
    """Where the code enforces its rules."""

    needs: list[Need] | None = None

    purpose: str | None = None

    rules: list[YggRule] | None = None

    screens: list[Screen] | None = None
    """The pages of the feature, with their states (ADR-0060 D14)."""

    state_machines: list[StateMachine] | None = None
    """The states the records of its entities go through, at most one per entity."""


class _DraftCapabilityParamRequired(t.TypedDict):
    slug: str

    title: str


class DraftCapabilityParam(_DraftCapabilityParamRequired, total=False):
    """The JSON of :class:`DraftCapability` as a dict, keyed by its JSON names: methods take either."""

    access: t.Sequence[AccessEntry | AccessEntryParam]

    entities: t.Sequence[Entity | EntityParam]
    """The data the capability keeps: its entities with their fields."""

    example_titles: dict[str, str]
    """Example titles, by example id."""

    examples: t.Sequence[Example | ExampleParam]

    hooks: t.Sequence[Hook | HookParam]
    """Where the code enforces its rules."""

    needs: t.Sequence[Need | NeedParam]

    purpose: str

    rules: t.Sequence[YggRule | YggRuleParam]

    screens: t.Sequence[Screen | ScreenParam]
    """The pages of the feature, with their states (ADR-0060 D14)."""

    state_machines: t.Sequence[StateMachine | StateMachineParam]
    """The states the records of its entities go through, at most one per entity."""
