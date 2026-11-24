# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BucketTagInput(BaseModel):
    """One bucket tag."""

    key: str

    value: str


class BucketTagInputParam(t.TypedDict):
    """The JSON of :class:`BucketTagInput` as a dict, keyed by its JSON names: methods take either."""

    key: str

    value: str
