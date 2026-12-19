# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AcknowledgeCodeAccessAsksRequest(BaseModel):
    """The resume messages the session's agent has read the decisions of."""

    resume_ids: list[UUID]
    """`resume_id`s of the asks whose decisions the agent read itself."""


class AcknowledgeCodeAccessAsksRequestParam(t.TypedDict):
    """The JSON of :class:`AcknowledgeCodeAccessAsksRequest` as a dict, keyed by its JSON names: methods take either."""

    resume_ids: list[UUID]
    """`resume_id`s of the asks whose decisions the agent read itself."""
