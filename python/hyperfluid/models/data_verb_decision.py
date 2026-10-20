# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_verb import DataVerb
    from .refusal_reason import RefusalReason


@dataclasses.dataclass(kw_only=True)
class DataVerbDecision(BaseModel):
    """Whether the caller may exercise one verb on a table, and why not."""

    allowed: bool

    reasons: list[RefusalReason]

    verb: DataVerb
