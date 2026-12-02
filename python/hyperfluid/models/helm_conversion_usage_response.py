# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HelmConversionUsageResponse(BaseModel):
    """The `HelmConversionUsageResponse` object."""

    cache_creation_input_tokens: int

    cache_read_input_tokens: int

    input_tokens: int

    output_tokens: int

    requests: int
