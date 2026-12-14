# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class YggRuleConditionOverBudgetVariant(BaseModel):
    """The monthly ceiling of the app's model keys, in Production, is above this many credits."""

    monthly_credits: int

    type: t.Literal["over_budget"] = "over_budget"


class YggRuleConditionOverBudgetVariantParam(t.TypedDict):
    """The JSON of :class:`YggRuleConditionOverBudgetVariant` as a dict, keyed by its JSON names: methods take either."""

    monthly_credits: int

    type: t.Literal["over_budget"]
