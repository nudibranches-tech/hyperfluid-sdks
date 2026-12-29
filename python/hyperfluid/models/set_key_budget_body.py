# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .spend_window import SpendWindow, SpendWindowLiteral


@dataclasses.dataclass(kw_only=True)
class SetKeyBudgetBody(BaseModel):
    """Set one ceiling on one API key."""

    api_key_id: UUID

    credits: int
    """Whole credits, as a human types them."""

    window: SpendWindow | SpendWindowLiteral


class SetKeyBudgetBodyParam(t.TypedDict):
    """The JSON of :class:`SetKeyBudgetBody` as a dict, keyed by its JSON names: methods take either."""

    api_key_id: UUID

    credits: int
    """Whole credits, as a human types them."""

    window: SpendWindow | SpendWindowLiteral
