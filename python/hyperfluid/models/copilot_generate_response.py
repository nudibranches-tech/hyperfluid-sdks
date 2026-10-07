# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .copilot_widget_proposal import CopilotWidgetProposal


@dataclasses.dataclass(kw_only=True)
class CopilotGenerateResponse(BaseModel):
    """The `CopilotGenerateResponse` object."""

    model: str
    """Model that produced the proposals."""

    widgets: list[CopilotWidgetProposal]

    notes: str | None = None
    """Copilot commentary shown in the chat (assumptions, caveats)."""
