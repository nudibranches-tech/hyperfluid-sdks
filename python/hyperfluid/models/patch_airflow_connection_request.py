# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .permission_level import PermissionLevel


@dataclasses.dataclass(kw_only=True)
class PatchAirflowConnectionRequest(BaseModel):
    """The `PatchAirflowConnectionRequest` object."""

    bucket_ref: str | None | Unset = UNSET

    catalog: str | None | Unset = UNSET
    """Travels with `trino_ref`, never alone: a target edit replaces the whole
    payload (see the `PATCH` handler), so changing the catalog of a Trino
    connection names its dock again in the same request. The console form
    reads both back from the projection, so it always has them to send.

    Same charset as the create body's, and checked for the same reason."""

    managed_postgresql_ref: str | None | Unset = UNSET

    permission_level: PermissionLevel | None | Unset = UNSET

    takeover_challenge: UUID | None | Unset = UNSET
    """A collision challenge copied from the current safe projection. The
    controller consumes it once after its own final observation."""

    trino_ref: str | None | Unset = UNSET
