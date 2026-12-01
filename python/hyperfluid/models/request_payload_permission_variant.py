# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .permission_request import PermissionRequest, PermissionRequestParam


@dataclasses.dataclass(kw_only=True)
class RequestPayloadPermissionVariant(BaseModel):
    """The `RequestPayloadPermissionVariant` object."""

    kind: t.Literal["permission"] = "permission"

    payload: PermissionRequest


class RequestPayloadPermissionVariantParam(t.TypedDict):
    """The JSON of :class:`RequestPayloadPermissionVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["permission"]

    payload: PermissionRequest | PermissionRequestParam
