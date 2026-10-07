# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateContextProviderBody(BaseModel):
    """Request to create a context provider."""

    config: t.Any
    """Configuration JSON based on provider type"""

    name: str

    provider_type: str
    """Provider type: "csv" or "http_api" """

    enabled: bool | None | Unset = UNSET

    sync_interval_seconds: int | None | Unset = UNSET
