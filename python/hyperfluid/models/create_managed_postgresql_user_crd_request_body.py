# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .permission_level import PermissionLevel


@dataclasses.dataclass(kw_only=True)
class CreateManagedPostgresqlUserCrdRequestBody(BaseModel):
    """The `CreateManagedPostgresqlUserCrdRequestBody` object."""

    username: str
    """Postgres role name. Lowercase letters, digits and underscores; must start
    with a letter or underscore. The CRD `metadata.name` is derived by
    replacing `_` with `-`, so the same identifier shows up in the UI, the
    Postgres cluster, and Kubernetes."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only)."""

    permission_level: PermissionLevel | None = None

    tags: list[str] | None = None
    """User-defined tags (DB-only)."""
