# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .spend_window import SpendWindow, SpendWindowLiteral


@dataclasses.dataclass(kw_only=True)
class LlmKeyLimitBudgetVariant(BaseModel):
    """A spend budget of the key over one window."""

    credits: int
    """Whole credits, as the budget is typed in the console."""

    type: t.Literal["budget"] = "budget"

    window: SpendWindow


class LlmKeyLimitBudgetVariantParam(t.TypedDict):
    """The JSON of :class:`LlmKeyLimitBudgetVariant` as a dict, keyed by its JSON names: methods take either."""

    credits: int
    """Whole credits, as the budget is typed in the console."""

    type: t.Literal["budget"]

    window: SpendWindow | SpendWindowLiteral
