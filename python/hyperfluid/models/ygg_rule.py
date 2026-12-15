# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class YggRule(BaseModel):
    """The `YggRule` object."""

    id: str

    text: str


class YggRuleParam(t.TypedDict):
    """The JSON of :class:`YggRule` as a dict, keyed by its JSON names: methods take either."""

    id: str

    text: str
