# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_metadata_response import SecretMetadataResponse


@dataclasses.dataclass(kw_only=True)
class ListSecretsResponse(BaseModel):
    """The `ListSecretsResponse` object."""

    current_path: str
    """The prefix the server used to compute this listing (echoed back for the UI)."""

    secrets: list[SecretMetadataResponse]

    total: int
    """Total number of secrets matching the filter, ignoring pagination."""

    common_prefixes: list[str] | None = None
    """Immediate sub-directory names under `current_path` (single-level listings only)."""
