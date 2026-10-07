# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunnerFlavorDtoLVariant(BaseModel):
    """The `RunnerFlavorDtoLVariant` object."""

    kind: t.Literal["l"] = "l"
