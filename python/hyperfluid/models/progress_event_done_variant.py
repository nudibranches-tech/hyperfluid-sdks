# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ProgressEventDoneVariant(BaseModel):
    """Everything asked is done."""

    type: t.Literal["done"] = "done"
