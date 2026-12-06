# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .self_limit_input import SelfLimitInput, SelfLimitInputParam


@dataclasses.dataclass(kw_only=True)
class SetSelfLimitsRequest(BaseModel):
    """`PUT .../sapience/budgets/limits` body: the WHOLE list of the organization's
    rows. A row absent from it is deleted, and sending the same list twice
    changes nothing."""

    limits: t.Sequence[SelfLimitInput | SelfLimitInputParam]


class SetSelfLimitsRequestParam(t.TypedDict):
    """The JSON of :class:`SetSelfLimitsRequest` as a dict, keyed by its JSON names: methods take either."""

    limits: t.Sequence[SelfLimitInput | SelfLimitInputParam]
