# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class DraftFocus(BaseModel):
    """The screen (and the element of it) a comment points at; neither for a comment on the whole app
    ("add a success screen", "make the buttons green")."""

    element: str | None | Unset = UNSET
    """The element of the screen as the sketch names it (`field:freezer`, `action:create`)."""

    screen: str | None | Unset = UNSET
    """The id of a Screen of the current draft (`s2`); absent for the whole app."""


class DraftFocusParam(t.TypedDict, total=False):
    """The JSON of :class:`DraftFocus` as a dict, keyed by its JSON names: methods take either."""

    element: str | None
    """The element of the screen as the sketch names it (`field:freezer`, `action:create`)."""

    screen: str | None
    """The id of a Screen of the current draft (`s2`); absent for the whole app."""
