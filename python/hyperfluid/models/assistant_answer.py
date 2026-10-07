# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AssistantAnswer(BaseModel):
    """The assistant's grounded answer plus machine-usable pointers the UI turns
    into one-click chips: `suggested_object_types`/`suggested_actions` are
    `api_name`s that MUST exist in the model (the server drops any the LLM
    invents before returning — same defence-in-depth posture as
    `sanitize_proposal`)."""

    answer: str

    suggested_actions: list[str] | None = None

    suggested_object_types: list[str] | None = None
