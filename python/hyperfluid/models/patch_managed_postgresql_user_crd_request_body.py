# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .permission_level import PermissionLevel


@dataclasses.dataclass(kw_only=True)
class PatchManagedPostgresqlUserCrdRequestBody(BaseModel):
    """The `PatchManagedPostgresqlUserCrdRequestBody` object."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only)."""

    permission_level: PermissionLevel | None | Unset = UNSET

    tags: list[str] | None | Unset = UNSET
    """User-defined tags (DB-only)."""
