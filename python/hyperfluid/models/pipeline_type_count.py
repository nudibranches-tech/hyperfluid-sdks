# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PipelineTypeCount(BaseModel):
    """One pipeline type's share of the organization's pipelines, for the "types
    in use" breakdown on the pipelines overview page."""

    count: int
    """Pipelines of this type, in the organization."""

    type: str
