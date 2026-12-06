# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .permission_request import PermissionRequest, PermissionRequestParam


@dataclasses.dataclass(kw_only=True)
class NarrowAccessRequestBody(BaseModel):
    """The `NarrowAccessRequestBody` object."""

    comment: str
    """Why it is approved for less, 1 to 2000 characters. Kept with the
    approval and shown to the requester."""

    payload: PermissionRequest | PermissionRequestParam

    impact_hash: str | None | Unset = UNSET
    """The `impact_hash` of the impact you read for this request
    (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when
    the request, or what approving it would do, is no longer what it was.
    The impact of the request as it stands, not of the narrower value."""


class _NarrowAccessRequestBodyParamRequired(t.TypedDict):
    comment: str
    """Why it is approved for less, 1 to 2000 characters. Kept with the
    approval and shown to the requester."""

    payload: PermissionRequest | PermissionRequestParam


class NarrowAccessRequestBodyParam(_NarrowAccessRequestBodyParamRequired, total=False):
    """The JSON of :class:`NarrowAccessRequestBody` as a dict, keyed by its JSON names: methods take either."""

    impact_hash: str | None
    """The `impact_hash` of the impact you read for this request
    (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when
    the request, or what approving it would do, is no longer what it was.
    The impact of the request as it stands, not of the narrower value."""
