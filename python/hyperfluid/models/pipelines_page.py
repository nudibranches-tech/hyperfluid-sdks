# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .pipeline_response_data import PipelineResponseData


@dataclasses.dataclass(kw_only=True)
class PipelinesPage(BaseModel):
    """One page of `GET /organizations/{organization_id}/pipelines`.

    Shape mirrors `ManagedPostgresqlBackupsPage` (`data`/`total`/`page`/`limit`) —
    same pagination contract, different resource."""

    data: list[PipelineResponseData]

    limit: int
    """Page size actually served."""

    page: int
    """Zero-based page index actually served."""

    total: int
    """Total rows matching the filters, ignoring `page`/`limit` — for the
    caller to compute page count."""
