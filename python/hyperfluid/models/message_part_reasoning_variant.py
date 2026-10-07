# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MessagePartReasoningVariant(BaseModel):
    """Model reasoning / thinking trace."""

    kind: t.Literal["reasoning"] = "reasoning"

    text: str

    id: str | None = None
    """opencode part id (`prt_...`); see `Text::id`."""
