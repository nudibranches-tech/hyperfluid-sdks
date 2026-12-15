# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DropDescribeRequest(BaseModel):
    """The `DropDescribeRequest` object."""

    ids: list[str]


class DropDescribeRequestParam(t.TypedDict):
    """The JSON of :class:`DropDescribeRequest` as a dict, keyed by its JSON names: methods take either."""

    ids: list[str]
