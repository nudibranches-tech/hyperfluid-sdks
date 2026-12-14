# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .assistant_state_kind import AssistantStateKind


@dataclasses.dataclass(kw_only=True)
class AssistantState(BaseModel):
    """The Assistant's part of a describe Change, as the page shows it at work."""

    state: AssistantStateKind

    error: str | None = None

    files: list[str] | None = None
    """The files it reads, from the repository root."""

    proposals: int | None = None
    """What it proposed so far."""

    refused: list[str] | None = None
    """Lines it wrote that are no proposal, each with why."""

    since: datetime | None = None
