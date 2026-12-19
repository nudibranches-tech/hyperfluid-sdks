# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scope_kind import ScopeKind


@dataclasses.dataclass(kw_only=True)
class SummaryRole(BaseModel):
    """One line of an invitation's summary: small, no ids."""

    environment_count: int
    """Environments the role applies to; 0 for the whole organization."""

    environment_names: list[str]
    """The first three, by name. Empty on the public preview."""

    role_name: str

    scope: ScopeKind

    implicit_default: bool | None = None
    """The role is the default one of a legacy invitation that named none."""
