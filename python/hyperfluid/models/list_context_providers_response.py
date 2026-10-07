# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .context_provider_response import ContextProviderResponse


@dataclasses.dataclass(kw_only=True)
class ListContextProvidersResponse(BaseModel):
    """Response for list of context providers."""

    providers: list[ContextProviderResponse]
