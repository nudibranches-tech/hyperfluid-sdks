# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeHandoffInput(BaseModel):
    """The finding a new session is handed (`…/red-team/runs/{run_id}/findings/{finding_id}`)."""

    finding_id: UUID
    """The record (`RedTeamFindingResponse.id`), not its identity."""

    run_id: UUID


class CodeHandoffInputParam(t.TypedDict):
    """The JSON of :class:`CodeHandoffInput` as a dict, keyed by its JSON names: methods take either."""

    finding_id: UUID
    """The record (`RedTeamFindingResponse.id`), not its identity."""

    run_id: UUID
