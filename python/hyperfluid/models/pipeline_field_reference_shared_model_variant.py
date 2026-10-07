# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PipelineFieldReferenceSharedModelVariant(BaseModel):
    """A model served by the LLM Gateway, by catalog name."""

    kind: t.Literal["shared_model"] = "shared_model"

    name: str
