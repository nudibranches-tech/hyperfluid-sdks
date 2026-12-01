# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class DecideAccessRequestBody(BaseModel):
    """The `DecideAccessRequestBody` object."""

    comment: str | None | Unset = UNSET
    """An optional note kept with the approval, at most 2000 characters."""


class DecideAccessRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`DecideAccessRequestBody` as a dict, keyed by its JSON names: methods take either."""

    comment: str | None
    """An optional note kept with the approval, at most 2000 characters."""
