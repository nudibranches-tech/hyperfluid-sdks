# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .assistant_state import AssistantState
    from .crawl_state import CrawlState
    from .describe_counts import DescribeCounts
    from .describe_row import DescribeRow


@dataclasses.dataclass(kw_only=True)
class DescribeView(BaseModel):
    """A describe Change's proposals as the Spec tab reads them (`GET …/changes/{id}/describe`)."""

    assistant: AssistantState

    change_id: UUID

    counts: DescribeCounts

    crawl: CrawlState

    rows: list[DescribeRow]
