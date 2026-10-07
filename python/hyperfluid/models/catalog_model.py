# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CatalogModel(BaseModel):
    """A model in the catalog, in our units.

    Token prices are micro-credits per million tokens; unit prices are
    micro-credits per image / request / search. One credit is one US dollar of
    upstream cost — see [`price`](super::price) for why none of this is a float."""

    available: bool

    completion_micro_credits_per_mtok: int

    description: str

    display_name: str

    first_seen_at: datetime

    has_price_tiers: bool
    """The model quotes a different price above some prompt length. The tiers
    are in `pricing["overrides"]`."""

    input_modalities: list[str]

    last_seen_at: datetime

    model_id: str

    output_modalities: list[str]

    pricing: dict[str, t.Any]

    prompt_micro_credits_per_mtok: int

    supported_parameters: list[str]

    updated_at: datetime

    vendor: str

    cache_read_micro_credits_per_mtok: int | None = None

    cache_write_micro_credits_per_mtok: int | None = None

    context_length: int | None = None

    image_micro_credits_per_unit: int | None = None

    internal_reasoning_micro_credits_per_mtok: int | None = None

    max_completion_tokens: int | None = None

    request_micro_credits_per_unit: int | None = None

    tokenizer: str | None = None

    web_search_micro_credits_per_unit: int | None = None
