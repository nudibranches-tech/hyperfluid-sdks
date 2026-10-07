# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .ai_agent_budgets_dto import AiAgentBudgetsDto
    from .ai_agent_data_source_dto import AiAgentDataSourceDto
    from .ai_agent_desired_state_dto import AiAgentDesiredStateDto
    from .ai_agent_inference_dto import AiAgentInferenceDto
    from .ai_agent_mail_dto import AiAgentMailDto


@dataclasses.dataclass(kw_only=True)
class CreateAiAgentRequest(BaseModel):
    """The `CreateAiAgentRequest` object."""

    harbor_id: UUID
    """Harbor (environment) the agent belongs to. Must be in the path org."""

    inference: AiAgentInferenceDto

    budgets: AiAgentBudgetsDto | None | Unset = UNSET

    context: str | None | Unset = UNSET
    """Extra context appended to the system prompt."""

    data_sources: list[AiAgentDataSourceDto] | None = None
    """Data docks the agent may read."""

    description: str | None | Unset = UNSET

    desired_state: AiAgentDesiredStateDto | None | Unset = UNSET

    interfaces: list[str] | None | Unset = UNSET
    """Interfaces the agent is reachable from. Defaults to ["web"]."""

    mail: AiAgentMailDto | None | Unset = UNSET

    mission: str | None | Unset = UNSET
    """The user's own instructions for a CAPABILITY, layered on top of the catalogue
    preamble in `system_prompt` — which, for a capability, is the console's rather
    than the user's. Kept separate so the runtime composes the two in a fixed order
    and user text cannot contradict the tool subset the capability was given (#3477)."""

    name: str | None | Unset = UNSET
    """Agent name (unique within the organization; slugified for the CR name).

    Optional for a CAPABILITY: a request naming `subagent_of` and a `speciality`
    the platform offers is named `"<agent name> <capability name>"`, so what a
    capability is called does not depend on which client created it. Required for
    anything else."""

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
    """The routing agent this one answers for, by CR name. Omit for a standalone
    agent. A subagent must declare a speciality and cannot have a mailbox."""

    system_prompt: str | None | Unset = UNSET
    """System prompt injected at the start of every agent run.

    Optional when `speciality` names a capability the platform offers: it is then
    filled from that capability's catalogue preamble. A preamble is deliberately
    not a client's to send — it is measured against the runtime, and a second copy
    in a client is a second copy to keep in step. `routing` still requires one:
    a router's prompt IS the user's own mission."""

    tools: list[str] | None | Unset = UNSET
    """Tools the agent may use: `ask_sender`, `hfctl` (all commands) or
    `hfctl:<command>`. An empty array means every tool and command.

    Omitting the field — which is not the same as sending `[]` — takes the subset
    the `speciality` comes with: the capability's own from the catalogue, or
    `ask_sender` + `ask_subagent` for `routing`."""
