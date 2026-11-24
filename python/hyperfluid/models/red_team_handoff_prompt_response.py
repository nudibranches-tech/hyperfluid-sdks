# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamHandoffPromptResponse(BaseModel):
    """The prompt to place in the workstation chat's composer (never sent by
    the console). Markdown: the console's instructions, then every string the
    audit wrote in one fenced code block whose fence no text inside can
    close, so the chat renders it as text."""

    finding_id: UUID

    prompt: str

    run_id: UUID

    workstation_id: UUID
