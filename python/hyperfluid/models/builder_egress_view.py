# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .team import Team


@dataclasses.dataclass(kw_only=True)
class BuilderEgressView(BaseModel):
    """The product-allowed hosts and who may change them."""

    allowed: list[str]
    """The hosts the product's architect allowed for its Builder sessions, oldest first. The
    template's own hosts (`egress` in `yggdrasil.yaml`) come on top of them."""

    may_allow: bool
    """The caller is in the team that decides: they may allow a host."""

    applied: int | None = None
    """After a change: how many Builder profiles of the product took it at once (1, or 0 when the
    product has none yet: its next run writes it)."""

    decided_by: Team | None = None
