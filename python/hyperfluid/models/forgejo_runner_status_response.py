# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ForgejoRunnerStatusResponse(BaseModel):
    """Lifecycle status of the Forgejo runner, derived from `ForgejoRunnerStatus`."""

    effective_egress_fqdns: list[str]
    """Every FQDN the runner's network policy currently allows: registry
    hosts, extra FQDNs and the resolved allow-lists."""

    registered: bool
    """Whether the runner has successfully registered with its Forgejo instance."""

    unresolved_allowlists: list[str]
    """Names from `allowlists` that could not be resolved on the most recent
    reconcile — a dangling reference (the `EgressAllowlist` was deleted or
    never existed in this harbor). Non-empty means the runner's egress
    policy is narrower than `allowlists` implies."""

    egress_observed_generation: int | None = None
    """CR generation the network policy was last rendered from."""

    message: str | None = None
    """Human-readable status message (last error or transition reason)."""

    observed_pod: str | None = None
    """Name of the Pod currently managed by the operator.  `null` before the
    Pod is created or after it is deleted."""

    phase: str | None = None
    """Current lifecycle phase string
    (`"Pending"`, `"Provisioning"`, `"Registering"`, `"Running"`, `"Failed"`).
    `null` before the operator acts on the CR."""
