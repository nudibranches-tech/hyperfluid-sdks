# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AddUser(BaseModel):
    """The `AddUser` object."""

    email: str


class AddUserParam(t.TypedDict):
    """The JSON of :class:`AddUser` as a dict, keyed by its JSON names: methods take either."""

    email: str
