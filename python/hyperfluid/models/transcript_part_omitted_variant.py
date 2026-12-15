# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TranscriptPartOmittedVariant(BaseModel):
    """Parts left out to keep the transcript under 4 MiB: the oldest after the prompt."""

    count: int

    kind: t.Literal["omitted"] = "omitted"
