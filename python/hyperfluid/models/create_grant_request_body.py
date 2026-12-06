# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .effect import Effect, EffectLiteral


@dataclasses.dataclass(kw_only=True)
class CreateGrantRequestBody(BaseModel):
    """The `CreateGrantRequestBody` object."""

    permission_id: UUID

    effect: Effect | EffectLiteral | None = None

    expires_at: datetime | None | Unset = UNSET
    """When an `allow` ends. Omit for a grant that lasts until it is revoked.
    At most 365 days ahead; a `deny` cannot expire (`GRANT_EXPIRY_INVALID`)."""

    reason: str | None | Unset = UNSET
    """Why access is given, recorded with the change (at most 2000 characters)."""

    resource_uuid: UUID | None | Unset = UNSET
    """Optional exact-resource anchor: the immutable DB id of the one resource
    this grant targets. Set it (with `scope_path` = that resource's exact path,
    no wildcard) for a grant managed from the resource itself — it then
    survives a slug rename and is cascade-removed when the resource is deleted.
    Omit for a path/pattern grant."""

    scope_path: str | None | Unset = UNSET
    """Optional scope: a path in the org resource tree (exact, an ancestor
    folder, or a `*`-suffixed wildcard), interpreted within the permission's
    own resource family. Omit (or empty) for an org-wide grant. The resource
    *type* is derived from `permission_id` — never sent — so a grant's type
    can't drift from the permission it gates."""


class _CreateGrantRequestBodyParamRequired(t.TypedDict):
    permission_id: UUID


class CreateGrantRequestBodyParam(_CreateGrantRequestBodyParamRequired, total=False):
    """The JSON of :class:`CreateGrantRequestBody` as a dict, keyed by its JSON names: methods take either."""

    effect: Effect | EffectLiteral

    expires_at: datetime | None
    """When an `allow` ends. Omit for a grant that lasts until it is revoked.
    At most 365 days ahead; a `deny` cannot expire (`GRANT_EXPIRY_INVALID`)."""

    reason: str | None
    """Why access is given, recorded with the change (at most 2000 characters)."""

    resource_uuid: UUID | None
    """Optional exact-resource anchor: the immutable DB id of the one resource
    this grant targets. Set it (with `scope_path` = that resource's exact path,
    no wildcard) for a grant managed from the resource itself — it then
    survives a slug rename and is cascade-removed when the resource is deleted.
    Omit for a path/pattern grant."""

    scope_path: str | None
    """Optional scope: a path in the org resource tree (exact, an ancestor
    folder, or a `*`-suffixed wildcard), interpreted within the permission's
    own resource family. Omit (or empty) for an org-wide grant. The resource
    *type* is derived from `permission_id` — never sent — so a grant's type
    can't drift from the permission it gates."""
