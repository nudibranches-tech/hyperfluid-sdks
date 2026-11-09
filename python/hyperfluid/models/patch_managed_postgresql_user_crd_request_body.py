# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .permission_level import PermissionLevel, PermissionLevelLiteral


@dataclasses.dataclass(kw_only=True)
class PatchManagedPostgresqlUserCrdRequestBody(BaseModel):
    """The `PatchManagedPostgresqlUserCrdRequestBody` object."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only)."""

    permission_level: PermissionLevel | PermissionLevelLiteral | None | Unset = UNSET

    tags: list[str] | None | Unset = UNSET
    """User-defined tags (DB-only)."""


class PatchManagedPostgresqlUserCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchManagedPostgresqlUserCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description (DB-only)."""

    permission_level: PermissionLevel | PermissionLevelLiteral | None

    tags: list[str] | None
    """User-defined tags (DB-only)."""
