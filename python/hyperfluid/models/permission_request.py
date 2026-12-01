# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .permission_target import PermissionTarget, PermissionTargetParam


@dataclasses.dataclass(kw_only=True)
class PermissionRequest(BaseModel):
    """The `PermissionRequest` object."""

    target: PermissionTarget

    duration_hours: int | None = None
    """Hours the access lasts once applied, 1 to 720; absent means it does not
    expire. An organization-wide role cannot expire."""

    resource_type: str | None = None

    resource_uuid: UUID | None = None
    """Pins the access to one resource, as the Access view of that resource does."""

    scope_path: str | None = None
    """Resource-tree path the access is limited to; absent means the whole
    organization."""


class _PermissionRequestParamRequired(t.TypedDict):
    target: PermissionTarget | PermissionTargetParam


class PermissionRequestParam(_PermissionRequestParamRequired, total=False):
    """The JSON of :class:`PermissionRequest` as a dict, keyed by its JSON names: methods take either."""

    duration_hours: int | None
    """Hours the access lasts once applied, 1 to 720; absent means it does not
    expire. An organization-wide role cannot expire."""

    resource_type: str | None

    resource_uuid: UUID | None
    """Pins the access to one resource, as the Access view of that resource does."""

    scope_path: str | None
    """Resource-tree path the access is limited to; absent means the whole
    organization."""
