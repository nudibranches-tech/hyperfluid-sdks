# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EnvVarSpecResponse(BaseModel):
    """The `EnvVarSpecResponse` object."""

    name: str

    value: str
