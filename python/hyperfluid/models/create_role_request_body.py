# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateRoleRequestBody(BaseModel):
    """The `CreateRoleRequestBody` object."""

    name: str
    """Role name, unique within the organization. System role names are reserved."""

    organization_id: UUID

    color: str | None | Unset = UNSET

    description: str | None | Unset = UNSET


class _CreateRoleRequestBodyParamRequired(t.TypedDict):
    name: str
    """Role name, unique within the organization. System role names are reserved."""

    organization_id: UUID


class CreateRoleRequestBodyParam(_CreateRoleRequestBodyParamRequired, total=False):
    """The JSON of :class:`CreateRoleRequestBody` as a dict, keyed by its JSON names: methods take either."""

    color: str | None

    description: str | None
