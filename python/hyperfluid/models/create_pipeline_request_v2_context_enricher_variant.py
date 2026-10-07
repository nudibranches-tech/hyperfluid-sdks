# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .create_context_enricher_pipeline_request import (
        CreateContextEnricherPipelineRequest,
    )


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2ContextEnricherVariant(BaseModel):
    """ContextEnricher: enrich Iceberg table rows with L0 abstracts and L1 overviews via LLM"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = (
        "create_context_enricher_pipeline_request",
    )

    create_context_enricher_pipeline_request: CreateContextEnricherPipelineRequest

    type: t.Literal["context_enricher"] = "context_enricher"
