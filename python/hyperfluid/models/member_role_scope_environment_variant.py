# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MemberRoleScopeEnvironmentVariant(BaseModel):
    """One environment."""

    id: UUID

    name: str

    slug: str

    type: t.Literal["environment"] = "environment"
