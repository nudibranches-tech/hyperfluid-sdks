# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetRolePermissionsRequestBody(BaseModel):
    """Replace a role's whole permission bundle in one request. The role editor
    stages adds/removes locally and saves the final set here, so a save is one
    round-trip + one projection refresh instead of one per toggle."""

    permission_ids: list[UUID]
    """The complete set of permission ids the role should hold after the save."""


class SetRolePermissionsRequestBodyParam(t.TypedDict):
    """The JSON of :class:`SetRolePermissionsRequestBody` as a dict, keyed by its JSON names: methods take either."""

    permission_ids: list[UUID]
    """The complete set of permission ids the role should hold after the save."""
