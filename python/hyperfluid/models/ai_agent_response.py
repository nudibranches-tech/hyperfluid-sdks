# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_budgets_dto import AiAgentBudgetsDto
    from .ai_agent_data_source_dto import AiAgentDataSourceDto
    from .ai_agent_decisions_dto import AiAgentDecisionsDto
    from .ai_agent_desired_state_dto import AiAgentDesiredStateDto
    from .ai_agent_inference_dto import AiAgentInferenceDto
    from .ai_agent_mail_dto import AiAgentMailDto
    from .ai_agent_status_response import AiAgentStatusResponse


@dataclasses.dataclass(kw_only=True)
class AiAgentResponse(BaseModel):
    """The `AiAgentResponse` object."""

    budgets: AiAgentBudgetsDto

    created_at: datetime

    data_sources: list[AiAgentDataSourceDto]

    desired_state: AiAgentDesiredStateDto

    harbor_id: UUID

    id: UUID

    inference: AiAgentInferenceDto

    interfaces: list[str]

    name: str

    organization_id: UUID

    owner_user_id: str

    question_set: list[str]

    slug: str
    """This agent's URL-safe identifier: its display name, slugified."""

    status: AiAgentStatusResponse

    system_prompt: str

    tools: list[str]

    updated_at: datetime

    allow_platform_tools: bool | None = None
    """The chat channels may drive general `hfctl`."""

    context: str | None = None

    decisions: AiAgentDecisionsDto | None = None

    description: str | None = None

    mail: AiAgentMailDto | None = None

    mission: str | None = None

    service_account_id: UUID | None = None

    speciality: str | None = None

    subagent_of: str | None = None
