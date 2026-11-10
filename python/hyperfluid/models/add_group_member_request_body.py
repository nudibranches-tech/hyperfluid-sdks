# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AddGroupMemberRequestBody(BaseModel):
    """The `AddGroupMemberRequestBody` object."""

    principal_id: UUID

    principal_type: str
    """`user` | `service_account`."""


class AddGroupMemberRequestBodyParam(t.TypedDict):
    """The JSON of :class:`AddGroupMemberRequestBody` as a dict, keyed by its JSON names: methods take either."""

    principal_id: UUID

    principal_type: str
    """`user` | `service_account`."""
