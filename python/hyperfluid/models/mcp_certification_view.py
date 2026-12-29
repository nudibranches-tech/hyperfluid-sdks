# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_certification_state import McpCertificationState


@dataclasses.dataclass(kw_only=True)
class McpCertificationView(BaseModel):
    """The `McpCertificationView` object."""

    name: str

    state: McpCertificationState

    valid_until: str

    evidence_ref: str | None = None
    """Shown to the platform only."""
