# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CopilotTurn(BaseModel):
    """One prior exchange, replayed to the model so iteration has context
    ("add the same for 2025") without the client resending full widgets
    (issue #2955)."""

    content: str

    role: str
    """"user" or "assistant"."""


class CopilotTurnParam(t.TypedDict):
    """The JSON of :class:`CopilotTurn` as a dict, keyed by its JSON names: methods take either."""

    content: str

    role: str
    """"user" or "assistant"."""
