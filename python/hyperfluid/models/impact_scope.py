# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .environment_ref import EnvironmentRef


@dataclasses.dataclass(kw_only=True)
class ImpactScope(BaseModel):
    """Where the access would reach."""

    everywhere: bool
    """The whole organization, environments created later included."""

    environment: EnvironmentRef | None = None

    scope_path: str | None = None
