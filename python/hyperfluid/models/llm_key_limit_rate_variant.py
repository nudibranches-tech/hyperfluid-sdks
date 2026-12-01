# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .rate_axis import RateAxis, RateAxisLiteral


@dataclasses.dataclass(kw_only=True)
class LlmKeyLimitRateVariant(BaseModel):
    """One rate axis of the key: requests or tokens per minute."""

    axis: RateAxis

    type: t.Literal["rate"] = "rate"

    value: int


class LlmKeyLimitRateVariantParam(t.TypedDict):
    """The JSON of :class:`LlmKeyLimitRateVariant` as a dict, keyed by its JSON names: methods take either."""

    axis: RateAxis | RateAxisLiteral

    type: t.Literal["rate"]

    value: int
