# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class ApplyStyle(BaseModel):
    """Apply a published Style to a product: `None` is the latest version."""

    version: int | None | Unset = UNSET


class ApplyStyleParam(t.TypedDict, total=False):
    """The JSON of :class:`ApplyStyle` as a dict, keyed by its JSON names: methods take either."""

    version: int | None
