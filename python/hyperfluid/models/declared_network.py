# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .declared_link import DeclaredLink


@dataclasses.dataclass(kw_only=True)
class DeclaredNetwork(BaseModel):
    """The `DeclaredNetwork` object."""

    egress_policy: bool

    exposed: bool

    exposure_hosts: list[str]

    ingress_policy: bool

    links_in: list[DeclaredLink]

    links_out: list[DeclaredLink]

    network_isolation: str | None = None
