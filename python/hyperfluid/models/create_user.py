# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateUser(BaseModel):
    """The `CreateUser` object."""

    email: str

    first_name: str

    last_name: str

    oauth_id: UUID

    organization_id: UUID | None | Unset = UNSET


class _CreateUserParamRequired(t.TypedDict):
    email: str

    first_name: str

    last_name: str

    oauth_id: UUID


class CreateUserParam(_CreateUserParamRequired, total=False):
    """The JSON of :class:`CreateUser` as a dict, keyed by its JSON names: methods take either."""

    organization_id: UUID | None
