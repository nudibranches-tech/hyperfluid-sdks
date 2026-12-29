# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class EscalateEgressItemRequest(BaseModel):
    """The `EscalateEgressItemRequest` object."""

    comment: str | None | Unset = UNSET


class EscalateEgressItemRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`EscalateEgressItemRequest` as a dict, keyed by its JSON names: methods take either."""

    comment: str | None
