# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LlmAsyncCounts(BaseModel):
    """How many batches, async requests and files an organization has: the totals of the three
    lists of the Deferred page, which show every row still stored (a row whose content is
    deleted stays as metadata until the metadata retention ends, and still counts)."""

    batches: int

    files: int

    requests: int
