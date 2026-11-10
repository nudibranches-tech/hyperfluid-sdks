# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateOrUpdateEgressAllowlistRequest(BaseModel):
    """Request body to create or fully replace an `EgressAllowlist`."""

    fqdns: list[str]
    """FQDNs a referencing workstation may reach. `1..=MAX_ALLOWLIST_FQDNS`
    entries, each validated by `egress_rules::validate_fqdn`."""

    description: str | None | Unset = UNSET

    display_name: str | None | Unset = UNSET

    name: str | None | Unset = UNSET
    """Desired CRD name (must be a DNS-1123 label). When absent on create, the
    server derives a slug from `display_name`. Ignored on update — the path
    `{name}` is authoritative."""


class _CreateOrUpdateEgressAllowlistRequestParamRequired(t.TypedDict):
    fqdns: list[str]
    """FQDNs a referencing workstation may reach. `1..=MAX_ALLOWLIST_FQDNS`
    entries, each validated by `egress_rules::validate_fqdn`."""


class CreateOrUpdateEgressAllowlistRequestParam(
    _CreateOrUpdateEgressAllowlistRequestParamRequired, total=False
):
    """The JSON of :class:`CreateOrUpdateEgressAllowlistRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    display_name: str | None

    name: str | None
    """Desired CRD name (must be a DNS-1123 label). When absent on create, the
    server derives a slug from `display_name`. Ignored on update — the path
    `{name}` is authoritative."""
