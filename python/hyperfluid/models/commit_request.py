# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CommitRequest(BaseModel):
    """The `CommitRequest` object."""

    message: str


class CommitRequestParam(t.TypedDict):
    """The JSON of :class:`CommitRequest` as a dict, keyed by its JSON names: methods take either."""

    message: str
