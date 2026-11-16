# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_widget_config import AiAgentWidgetConfig
    from .ai_agent_widget_phase_dto import AiAgentWidgetPhaseDto
    from .ai_agent_widget_script import AiAgentWidgetScript


@dataclasses.dataclass(kw_only=True)
class AiAgentWidgetResponse(BaseModel):
    """The `AiAgentWidgetResponse` object."""

    effective_max_question_length: int
    """The question cap visitors get, with the default applied."""

    enabled: bool

    phase: AiAgentWidgetPhaseDto

    warnings: list[str]
    """What the owner should know before exposing this agent to anonymous visitors:
    what it can read, its service account's rights, and a proxy configuration
    that makes every visitor share one rate limit. Never blocks on its own."""

    config: AiAgentWidgetConfig | None = None

    ineligible_reason: str | None = None
    """Why this agent cannot have a widget (a capability, no explicit tool list,
    general hfctl), when it cannot: enabling is refused with this message."""

    script: AiAgentWidgetScript | None = None

    widget_id: str | None = None
    """`wa_…`, the snippet's `data-agent`. Absent until the first enable."""
