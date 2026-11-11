# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SystemOneAnswerNoulVariant(BaseModel):
    """The `SystemOneAnswerNoulVariant` object."""

    noul: float
    """P(yes)."""

    type: t.Literal["noul"] = "noul"
