# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .screen_state import ScreenState, ScreenStateParam


@dataclasses.dataclass(kw_only=True)
class Screen(BaseModel):
    """A page of the product with its states (`s<n>`, shown S-n). The fields after `actions` came with
    ADR-0060 D14: each is skipped when empty, so a v1 Screen keeps its hash and its approvals."""

    id: str

    title: str

    actions: list[str] | None = None
    """`create`, `update` or a transition of the entity."""

    entity: str | None = None
    """The entity it shows, when it shows one."""

    fields: list[str] | None = None
    """Field ids of the entity."""

    look: str | None = None
    """What is where, the emphasis, the density: at most 500 characters."""

    path: str | None = None
    """Where it is in the app (`/batches/{id}`)."""

    purpose: str | None = None

    roles: list[str] | None = None
    """The Role ids it is for."""

    serves: list[str] | None = None
    """The Need, Example, Access and Rule ids it serves."""

    states: list[ScreenState] | None = None

    widths: list[int] | None = None
    """The widths it is rendered at; none written reads from its Roles' devices."""


class _ScreenParamRequired(t.TypedDict):
    id: str

    title: str


class ScreenParam(_ScreenParamRequired, total=False):
    """The JSON of :class:`Screen` as a dict, keyed by its JSON names: methods take either."""

    actions: list[str]
    """`create`, `update` or a transition of the entity."""

    entity: str | None
    """The entity it shows, when it shows one."""

    fields: list[str]
    """Field ids of the entity."""

    look: str | None
    """What is where, the emphasis, the density: at most 500 characters."""

    path: str | None
    """Where it is in the app (`/batches/{id}`)."""

    purpose: str

    roles: list[str]
    """The Role ids it is for."""

    serves: list[str]
    """The Need, Example, Access and Rule ids it serves."""

    states: t.Sequence[ScreenState | ScreenStateParam]

    widths: list[int]
    """The widths it is rendered at; none written reads from its Roles' devices."""
