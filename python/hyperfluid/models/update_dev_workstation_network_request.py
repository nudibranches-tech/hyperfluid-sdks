# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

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


class UpdateDevWorkstationNetworkRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateDevWorkstationNetworkRequest` as a dict, keyed by its JSON names: methods take either."""

    allowlists: list[str] | None
    """Replaces the workstation's referenced `EgressAllowlist` names when
    present. Each must exist in the workstation's harbor namespace."""

    egress_profile: str | None
    """Egress allow-list profile: `default` | `restricted` | `extended`."""

    extra_fqdns: list[str] | None
    """Replaces the workstation's extra FQDNs when present."""

    llm_providers: list[str] | None
    """Replaces the workstation's selected managed LLM providers when present."""
