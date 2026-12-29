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
class UpdateAiAgentRequest(BaseModel):
    """Partial update. Only present fields are applied. Empty strings clear
    `description` / `context` / `inference.model`."""

    allow_platform_tools: bool | None | Unset = UNSET
    """Let the chat channels (Matrix, Slack, Discord) drive this agent although its
    tools include general `hfctl` (or every tool), i.e. the organization's
    service account. `false` removes the override; a channel that
    needs it is then refused."""

    budgets: AiAgentBudgetsDto | AiAgentBudgetsDtoParam | None | Unset = UNSET

    context: str | None | Unset = UNSET

    data_sources: (
        t.Sequence[AiAgentDataSourceDto | AiAgentDataSourceDtoParam] | None | Unset
    ) = UNSET

    decisions: AiAgentDecisionsDto | AiAgentDecisionsDtoParam | None | Unset = UNSET

    description: str | None | Unset = UNSET

    desired_state: (
        AiAgentDesiredStateDto | AiAgentDesiredStateDtoLiteral | None | Unset
    ) = UNSET

    detach_service_account: bool | None | Unset = UNSET
    """True detaches the current service account."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    inference: AiAgentInferenceDto | AiAgentInferenceDtoParam | None | Unset = UNSET

    interfaces: list[str] | None | Unset = UNSET

    mail: AiAgentMailDto | AiAgentMailDtoParam | None | Unset = UNSET

    mission: str | None | Unset = UNSET
    """Replaces this capability's own instructions. An empty string clears them."""

    question_set: list[str] | None | Unset = UNSET

    service_account_id: UUID | None | Unset = UNSET
    """Attach this service account. Ignored when `detach_service_account`."""

    speciality: str | None | Unset = UNSET
    """Replaces the speciality. An empty string clears it."""

    subagent_of: str | None | Unset = UNSET
    """Replaces the owning router. An empty string detaches the subagent."""

    system_prompt: str | None | Unset = UNSET

    tools: list[str] | None | Unset = UNSET
    """Replaces the tool list. An empty array restores every tool and command."""


class UpdateAiAgentRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateAiAgentRequest` as a dict, keyed by its JSON names: methods take either."""

    allow_platform_tools: bool | None
    """Let the chat channels (Matrix, Slack, Discord) drive this agent although its
    tools include general `hfctl` (or every tool), i.e. the organization's
    service account. `false` removes the override; a channel that
    needs it is then refused."""

    budgets: AiAgentBudgetsDto | AiAgentBudgetsDtoParam | None

    context: str | None

    data_sources: t.Sequence[AiAgentDataSourceDto | AiAgentDataSourceDtoParam] | None

    decisions: AiAgentDecisionsDto | AiAgentDecisionsDtoParam | None

    description: str | None

    desired_state: AiAgentDesiredStateDto | AiAgentDesiredStateDtoLiteral | None

    detach_service_account: bool | None
    """True detaches the current service account."""

    egress: WorkloadEgress | WorkloadEgressParam | None

    inference: AiAgentInferenceDto | AiAgentInferenceDtoParam | None

    interfaces: list[str] | None

    mail: AiAgentMailDto | AiAgentMailDtoParam | None

    mission: str | None
    """Replaces this capability's own instructions. An empty string clears them."""

    question_set: list[str] | None

    service_account_id: UUID | None
    """Attach this service account. Ignored when `detach_service_account`."""

    speciality: str | None
    """Replaces the speciality. An empty string clears it."""

    subagent_of: str | None
    """Replaces the owning router. An empty string detaches the subagent."""

    system_prompt: str | None

    tools: list[str] | None
    """Replaces the tool list. An empty array restores every tool and command."""
