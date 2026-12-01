# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PermissionTargetRoleVariant(BaseModel):
    """A role of the organization: every permission of its bundle."""

    role_id: UUID

    type: t.Literal["role"] = "role"


class PermissionTargetRoleVariantParam(t.TypedDict):
    """The JSON of :class:`PermissionTargetRoleVariant` as a dict, keyed by its JSON names: methods take either."""

    role_id: UUID

    type: t.Literal["role"]
