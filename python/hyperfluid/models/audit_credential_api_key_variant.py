# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AuditCredentialApiKeyVariant(BaseModel):
    """The `api_keys` row, never the key."""

    id: UUID

    type: t.Literal["api_key"] = "api_key"
