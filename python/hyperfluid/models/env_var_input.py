# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EnvVarInput(BaseModel):
    """The `EnvVarInput` object."""

    name: str

    value: str


class EnvVarInputParam(t.TypedDict):
    """The JSON of :class:`EnvVarInput` as a dict, keyed by its JSON names: methods take either."""

    name: str

    value: str
