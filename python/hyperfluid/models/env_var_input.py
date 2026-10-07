# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EnvVarInput(BaseModel):
    """The `EnvVarInput` object."""

    name: str

    value: str
