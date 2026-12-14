# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .describe_area import DescribeArea
    from .describe_origin import DescribeOrigin
    from .describe_proposal import DescribeProposal
    from .page_render import PageRender
    from .row_status import RowStatus


@dataclasses.dataclass(kw_only=True)
class DescribeRow(BaseModel):
    """One proposal of a describe Change, as stored and as shown."""

    area: DescribeArea

    by_ai: bool
    """The Assistant wrote it (or named it, for a crawled page)."""

    id: str
    """`d1`, `d2`… in the order they were proposed."""

    origin: DescribeOrigin

    proposal: DescribeProposal

    status: RowStatus

    title: str
    """"Part app", "Entity batch", "QC lead", "/batches"."""

    detail: str | None = None
    """"6 fields", "web · :8000"."""

    issue: str | None = None
    """Why it cannot be kept as it is (it does not apply to the branch)."""

    page: str | None = None
    """The page template a crawl found (`/batches/{id}`): what the Assistant names."""

    render: PageRender | None = None
