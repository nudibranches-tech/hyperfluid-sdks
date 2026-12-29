# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .permission_level import PermissionLevel, PermissionLevelLiteral


@dataclasses.dataclass(kw_only=True)
class CreateManagedPostgresqlUserCrdRequestBody(BaseModel):
    """The `CreateManagedPostgresqlUserCrdRequestBody` object."""

    username: str
    """Postgres role name. Lowercase letters, digits and underscores; must start
    with a letter or underscore."""

    description: str | None | Unset = UNSET
    """Optional description."""

    permission_level: PermissionLevel | PermissionLevelLiteral | None = None

    tags: list[str] | None = None
    """User-defined tags."""


class _CreateManagedPostgresqlUserCrdRequestBodyParamRequired(t.TypedDict):
    username: str
    """Postgres role name. Lowercase letters, digits and underscores; must start
    with a letter or underscore."""


class CreateManagedPostgresqlUserCrdRequestBodyParam(
    _CreateManagedPostgresqlUserCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateManagedPostgresqlUserCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description."""

    permission_level: PermissionLevel | PermissionLevelLiteral

    tags: list[str]
    """User-defined tags."""
