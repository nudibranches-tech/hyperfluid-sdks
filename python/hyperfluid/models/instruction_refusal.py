# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InstructionRefusal(BaseModel):
    """Why an instruction failed, as the route would have refused it: the status and the body, so the
    console words it as it words any refusal."""

    problem: dict[str, t.Any]
    """The `Problem` the route would have answered."""

    status: int
