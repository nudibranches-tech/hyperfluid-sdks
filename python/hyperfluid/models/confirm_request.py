# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ConfirmRequest(BaseModel):
    """`POST …/environments/{kind}/decommission` and `…/data/delete`: the confirmation the person
    typed, `<product slug>/<environment>`."""

    confirm: str


class ConfirmRequestParam(t.TypedDict):
    """The JSON of :class:`ConfirmRequest` as a dict, keyed by its JSON names: methods take either."""

    confirm: str
