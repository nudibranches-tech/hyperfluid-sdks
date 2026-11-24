# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .condition_kind import ConditionKind


@dataclasses.dataclass(kw_only=True)
class RedTeamCondition(BaseModel):
    """The `RedTeamCondition` object."""

    description: str

    kind: ConditionKind
