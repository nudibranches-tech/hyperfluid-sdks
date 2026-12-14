# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Need(BaseModel):
    """The `Need` object."""

    id: str

    shall: str
    """The same need as a requirement: contains SHALL or MUST."""

    text: str


class NeedParam(t.TypedDict):
    """The JSON of :class:`Need` as a dict, keyed by its JSON names: methods take either."""

    id: str

    shall: str
    """The same need as a requirement: contains SHALL or MUST."""

    text: str
