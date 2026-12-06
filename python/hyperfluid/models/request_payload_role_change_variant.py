# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .role_change_request import RoleChangeRequest, RoleChangeRequestParam


@dataclasses.dataclass(kw_only=True)
class RequestPayloadRoleChangeVariant(BaseModel):
    """The `RequestPayloadRoleChangeVariant` object."""

    kind: t.Literal["role_change"] = "role_change"

    payload: RoleChangeRequest


class RequestPayloadRoleChangeVariantParam(t.TypedDict):
    """The JSON of :class:`RequestPayloadRoleChangeVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["role_change"]

    payload: RoleChangeRequest | RoleChangeRequestParam
