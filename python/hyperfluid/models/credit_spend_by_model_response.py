# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .credit_spend_by_model import CreditSpendByModel


@dataclasses.dataclass(kw_only=True)
class CreditSpendByModelResponse(BaseModel):
    """The `CreditSpendByModelResponse` object."""

    models: list[CreditSpendByModel]
