# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UpdateAccountProfile(BaseModel):
    """The `UpdateAccountProfile` object."""

    first_name: str

    last_name: str


class UpdateAccountProfileParam(t.TypedDict):
    """The JSON of :class:`UpdateAccountProfile` as a dict, keyed by its JSON names: methods take either."""

    first_name: str

    last_name: str
