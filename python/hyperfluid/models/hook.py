# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Hook(BaseModel):
    """The `Hook` object."""

    entity: str

    id: str

    on: str
    """`create`, `update` or `transition:<id>`."""

    rule: str
    """The rule it enforces."""


class HookParam(t.TypedDict):
    """The JSON of :class:`Hook` as a dict, keyed by its JSON names: methods take either."""

    entity: str

    id: str

    on: str
    """`create`, `update` or `transition:<id>`."""

    rule: str
    """The rule it enforces."""
