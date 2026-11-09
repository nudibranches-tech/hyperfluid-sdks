# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .agent_decision_use_dto import AgentDecisionUseDto, AgentDecisionUseDtoParam


@dataclasses.dataclass(kw_only=True)
class AiAgentDecisionsDto(BaseModel):
    """Decision models the agent consults (decision-models.md section 6.2).

    `routing` is accepted on a routing agent only, `grounding` on an agent that can
    retrieve content (`search` or `query`). A threshold left out is the runtime's
    constant (routing 0.80, grounding 0.50) and is never filled in here."""

    grounding: AgentDecisionUseDto | None = None

    routing: AgentDecisionUseDto | None = None


class AiAgentDecisionsDtoParam(t.TypedDict, total=False):
    """The JSON of :class:`AiAgentDecisionsDto` as a dict, keyed by its JSON names: methods take either."""

    grounding: AgentDecisionUseDto | AgentDecisionUseDtoParam | None

    routing: AgentDecisionUseDto | AgentDecisionUseDtoParam | None
