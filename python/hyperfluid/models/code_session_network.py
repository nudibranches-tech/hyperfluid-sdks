# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_always_allowed_dto import CodeAlwaysAllowedDto
    from .code_blocked_destination import CodeBlockedDestination
    from .code_network_access_dto import CodeNetworkAccessDto


@dataclasses.dataclass(kw_only=True)
class CodeSessionNetwork(BaseModel):
    """The sandbox's network: what its profile opens and what was refused."""

    access: CodeNetworkAccessDto

    allowed: list[str]
    """Internet hosts the policy allows, as the operator applied it."""

    always_allowed: list[CodeAlwaysAllowedDto]

    blocked: list[CodeBlockedDestination]
    """Refused destinations over the last `window_secs`, most recent first."""

    blocked_available: bool
    """`false` when flow visibility (Cilium Hubble) is off or did not
    answer: `blocked` is then empty without meaning nothing was refused."""

    package_managers: bool
    """The curated package registries are reachable."""

    window_secs: int
