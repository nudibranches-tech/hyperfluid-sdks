# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunnerFlavorDtoC8Variant(BaseModel):
    """The `RunnerFlavorDtoC8Variant` object."""

    kind: t.Literal["c8"] = "c8"
