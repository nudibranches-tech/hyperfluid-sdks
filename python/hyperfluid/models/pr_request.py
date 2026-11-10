# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PrRequest(BaseModel):
    """The `PrRequest` object."""

    title: str

    body: str | None = None


class _PrRequestParamRequired(t.TypedDict):
    title: str


class PrRequestParam(_PrRequestParamRequired, total=False):
    """The JSON of :class:`PrRequest` as a dict, keyed by its JSON names: methods take either."""

    body: str
