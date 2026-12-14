# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessEntry(BaseModel):
    """The `AccessEntry` object."""

    actions: list[str]
    """`read`, `create`, `update` or a transition of the entity."""

    entity: str

    id: str

    role: str


class AccessEntryParam(t.TypedDict):
    """The JSON of :class:`AccessEntry` as a dict, keyed by its JSON names: methods take either."""

    actions: list[str]
    """`read`, `create`, `update` or a transition of the entity."""

    entity: str

    id: str

    role: str
