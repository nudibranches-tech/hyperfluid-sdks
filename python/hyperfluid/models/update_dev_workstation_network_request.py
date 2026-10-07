# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateDevWorkstationNetworkRequest(BaseModel):
    """Partial update of a workstation's egress network settings. Every field is
    optional; only present fields are applied to the CR `spec.network`."""

    allowlists: list[str] | None | Unset = UNSET
    """Replaces the workstation's referenced `EgressAllowlist` names when
    present. Each must exist in the workstation's harbor namespace."""

    egress_profile: str | None | Unset = UNSET
    """Egress allow-list profile: `default` | `restricted` | `extended`."""

    extra_fqdns: list[str] | None | Unset = UNSET
    """Replaces the workstation's extra FQDNs when present."""

    llm_providers: list[str] | None | Unset = UNSET
    """Replaces the workstation's selected managed LLM providers when present."""
