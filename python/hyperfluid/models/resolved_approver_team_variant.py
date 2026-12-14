# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ResolvedApproverTeamVariant(BaseModel):
    """Any member of the team but the version's writers (`excluded`)."""

    excluded: list[UUID]

    group_id: UUID

    type: t.Literal["team"] = "team"
