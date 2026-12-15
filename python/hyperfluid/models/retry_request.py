# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class RetryRequest(BaseModel):
    """ "Try again", or "Try again with a note"."""

    note: str | None | Unset = UNSET


class RetryRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`RetryRequest` as a dict, keyed by its JSON names: methods take either."""

    note: str | None
