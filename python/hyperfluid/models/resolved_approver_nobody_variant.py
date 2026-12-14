# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ResolvedApproverNobodyVariant(BaseModel):
    """Nobody can: the rule names the app's owner team and the product has none."""

    type: t.Literal["nobody"] = "nobody"
