# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunnerFlavorDtoC2Variant(BaseModel):
    """The `RunnerFlavorDtoC2Variant` object."""

    kind: t.Literal["c2"] = "c2"
