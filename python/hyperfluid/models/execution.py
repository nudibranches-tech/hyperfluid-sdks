# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Execution(BaseModel):
    """The `Execution` object."""

    attacker_perspective: str

    instructions: list[str]

    observed_result: str

    payloads: list[str]
