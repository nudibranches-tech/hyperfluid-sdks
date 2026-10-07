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
class UpdateAiAgentRequest(BaseModel):
    """Partial update. Only present fields are applied. Empty strings clear
    `description` / `context` / `inference.model`."""

    budgets: AiAgentBudgetsDto | None | Unset = UNSET

    context: str | None | Unset = UNSET

    data_sources: list[AiAgentDataSourceDto] | None | Unset = UNSET

    description: str | None | Unset = UNSET

    desired_state: AiAgentDesiredStateDto | None | Unset = UNSET

    detach_service_account: bool | None | Unset = UNSET
    """True detaches the current service account."""

    inference: AiAgentInferenceDto | None | Unset = UNSET

    interfaces: list[str] | None | Unset = UNSET

    mail: AiAgentMailDto | None | Unset = UNSET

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
