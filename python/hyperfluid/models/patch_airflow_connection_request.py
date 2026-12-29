# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .airflow_connection_permission_level import (
        AirflowConnectionPermissionLevel,
        AirflowConnectionPermissionLevelLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class PatchAirflowConnectionRequest(BaseModel):
    """The `PatchAirflowConnectionRequest` object."""

    bucket_ref: str | None | Unset = UNSET

    catalog: str | None | Unset = UNSET
    """Travels with `trino_ref`, never alone: an edit replaces the whole target, so changing the
    catalog of a Trino connection names its dock again in the same request."""

    managed_postgresql_ref: str | None | Unset = UNSET

    permission_level: (
        AirflowConnectionPermissionLevel
        | AirflowConnectionPermissionLevelLiteral
        | None
        | Unset
    ) = UNSET

    takeover_challenge: UUID | None | Unset = UNSET
    """A collision challenge copied from the current safe projection,
    usable once."""

    trino_ref: str | None | Unset = UNSET


class PatchAirflowConnectionRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchAirflowConnectionRequest` as a dict, keyed by its JSON names: methods take either."""

    bucket_ref: str | None

    catalog: str | None
    """Travels with `trino_ref`, never alone: an edit replaces the whole target, so changing the
    catalog of a Trino connection names its dock again in the same request."""

    managed_postgresql_ref: str | None

    permission_level: (
        AirflowConnectionPermissionLevel
        | AirflowConnectionPermissionLevelLiteral
        | None
    )

    takeover_challenge: UUID | None
    """A collision challenge copied from the current safe projection,
    usable once."""

    trino_ref: str | None
