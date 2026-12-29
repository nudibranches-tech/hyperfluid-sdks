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

    duration_ms: int | None = None
    """How long it took, in milliseconds; absent while it runs and on
    engines that do not say."""

    id: str | None = None
    """Id of the part (`prt_...`)."""
