# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TagsRewriteKindCount(BaseModel):
    """How many resources of one kind a tag rewrite changed or left as they were."""

    count: int

    kind: str
    """The tagged kind, as the organization tag view names it (`airflow`, `secret`…)."""
