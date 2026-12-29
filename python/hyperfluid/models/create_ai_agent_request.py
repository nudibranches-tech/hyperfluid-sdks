# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .ai_agent_budgets_dto import AiAgentBudgetsDto, AiAgentBudgetsDtoParam
    from .ai_agent_data_source_dto import (
        AiAgentDataSourceDto,
        AiAgentDataSourceDtoParam,
    )
    from .ai_agent_decisions_dto import AiAgentDecisionsDto, AiAgentDecisionsDtoParam
    from .ai_agent_desired_state_dto import (
        AiAgentDesiredStateDto,
        AiAgentDesiredStateDtoLiteral,
    )
    from .ai_agent_inference_dto import AiAgentInferenceDto, AiAgentInferenceDtoParam
    from .ai_agent_mail_dto import AiAgentMailDto, AiAgentMailDtoParam
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class CreateAiAgentRequest(BaseModel):
    """The `CreateAiAgentRequest` object."""

    harbor_id: UUID
    """Harbor (environment) the agent belongs to. Must be in the path org."""

    inference: AiAgentInferenceDto | AiAgentInferenceDtoParam

    budgets: AiAgentBudgetsDto | AiAgentBudgetsDtoParam | None | Unset = UNSET

    context: str | None | Unset = UNSET
    """Extra context appended to the system prompt."""

    data_sources: (
        t.Sequence[AiAgentDataSourceDto | AiAgentDataSourceDtoParam] | None
    ) = None
    """Data docks the agent may read."""

    decisions: AiAgentDecisionsDto | AiAgentDecisionsDtoParam | None | Unset = UNSET

    description: str | None | Unset = UNSET

    desired_state: (
        AiAgentDesiredStateDto | AiAgentDesiredStateDtoLiteral | None | Unset
    ) = UNSET

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    interfaces: list[str] | None | Unset = UNSET
    """Interfaces the agent is reachable from. Defaults to ["web"]."""

    mail: AiAgentMailDto | AiAgentMailDtoParam | None | Unset = UNSET

    mission: str | None | Unset = UNSET
    """The user's own instructions for a CAPABILITY, layered on top of the catalogue
    preamble in `system_prompt` — which, for a capability, is the console's rather
    than the user's. Kept separate so the runtime composes the two in a fixed order
    and user text cannot contradict the tool subset the capability was given."""

    name: str | None | Unset = UNSET
    """Agent name, unique within the organization."""

    question_set: list[str] | None = None
    """Intent-extraction question set."""

    service_account_id: UUID | None | Unset = UNSET
    """Hyperfluid Service-Account entity id the agent authenticates as. Must
    be viewer-scoped. Optional at creation."""

    speciality: str | None | Unset = UNSET
    """What this agent is for, and what a routing agent matches a question
    against: `routing`, `platform-ops`, `data-sql`, `documents`, or a value of
    your own. Omit for an unspecialized agent."""

    subagent_of: str | None | Unset = UNSET
    """The routing agent this one answers for, by its slug. Omit for a standalone
    agent. A subagent must declare a speciality and cannot have a mailbox."""

    system_prompt: str | None | Unset = UNSET
    """System prompt injected at the start of every agent run."""

    tools: list[str] | None | Unset = UNSET
    """Tools the agent may use: `ask_sender`, `hfctl` (all commands) or
    `hfctl:<command>`. An empty array means every tool and command."""


class _CreateAiAgentRequestParamRequired(t.TypedDict):
    harbor_id: UUID
    """Harbor (environment) the agent belongs to. Must be in the path org."""

    inference: AiAgentInferenceDto | AiAgentInferenceDtoParam


class CreateAiAgentRequestParam(_CreateAiAgentRequestParamRequired, total=False):
    """The JSON of :class:`CreateAiAgentRequest` as a dict, keyed by its JSON names: methods take either."""

    budgets: AiAgentBudgetsDto | AiAgentBudgetsDtoParam | None

    context: str | None
    """Extra context appended to the system prompt."""

    data_sources: t.Sequence[AiAgentDataSourceDto | AiAgentDataSourceDtoParam]
    """Data docks the agent may read."""

    decisions: AiAgentDecisionsDto | AiAgentDecisionsDtoParam | None

    description: str | None

    desired_state: AiAgentDesiredStateDto | AiAgentDesiredStateDtoLiteral | None

    egress: WorkloadEgress | WorkloadEgressParam | None

    interfaces: list[str] | None
    """Interfaces the agent is reachable from. Defaults to ["web"]."""

    mail: AiAgentMailDto | AiAgentMailDtoParam | None

    mission: str | None
    """The user's own instructions for a CAPABILITY, layered on top of the catalogue
    preamble in `system_prompt` — which, for a capability, is the console's rather
    than the user's. Kept separate so the runtime composes the two in a fixed order
    and user text cannot contradict the tool subset the capability was given."""

    name: str | None
    """Agent name, unique within the organization."""

    question_set: list[str]
    """Intent-extraction question set."""

    service_account_id: UUID | None
    """Hyperfluid Service-Account entity id the agent authenticates as. Must
    be viewer-scoped. Optional at creation."""

    speciality: str | None
    """What this agent is for, and what a routing agent matches a question
    against: `routing`, `platform-ops`, `data-sql`, `documents`, or a value of
    your own. Omit for an unspecialized agent."""

    subagent_of: str | None
    """The routing agent this one answers for, by its slug. Omit for a standalone
    agent. A subagent must declare a speciality and cannot have a mailbox."""

    system_prompt: str | None
    """System prompt injected at the start of every agent run."""

    tools: list[str] | None
    """Tools the agent may use: `ask_sender`, `hfctl` (all commands) or
    `hfctl:<command>`. An empty array means every tool and command."""
