# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_attacher_dto import EgressAttacherDto


@dataclasses.dataclass(kw_only=True)
class EgressListImpactResponse(BaseModel):
    """The `EgressListImpactResponse` object."""

    attached: list[EgressAttacherDto]

    count: int
