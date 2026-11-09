# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SenderPattern(BaseModel):
    """A sender pattern used to filter inbound email by the `From` address.
    The pattern is matched case-insensitively as an exact address or domain suffix."""

    pattern: str


class SenderPatternParam(t.TypedDict):
    """The JSON of :class:`SenderPattern` as a dict, keyed by its JSON names: methods take either."""

    pattern: str
