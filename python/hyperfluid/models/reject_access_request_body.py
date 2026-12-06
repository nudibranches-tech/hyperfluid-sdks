# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .permission_request import PermissionRequest, PermissionRequestParam


@dataclasses.dataclass(kw_only=True)
class RejectAccessRequestBody(BaseModel):
    """The `RejectAccessRequestBody` object."""

    reason: str
    """Why it is rejected, 1 to 2000 characters. Shown to the requester."""

    impact_hash: str | None | Unset = UNSET
    """The `impact_hash` of the impact you read for this request
    (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when
    the request, or what approving it would do, is no longer what it was.
    Optional: rejecting is safe on a changed request, but a digest that is
    sent is checked."""

    suggestion: PermissionRequest | PermissionRequestParam | None | Unset = UNSET


class _RejectAccessRequestBodyParamRequired(t.TypedDict):
    reason: str
    """Why it is rejected, 1 to 2000 characters. Shown to the requester."""


class RejectAccessRequestBodyParam(_RejectAccessRequestBodyParamRequired, total=False):
    """The JSON of :class:`RejectAccessRequestBody` as a dict, keyed by its JSON names: methods take either."""

    impact_hash: str | None
    """The `impact_hash` of the impact you read for this request
    (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when
    the request, or what approving it would do, is no longer what it was.
    Optional: rejecting is safe on a changed request, but a digest that is
    sent is checked."""

    suggestion: PermissionRequest | PermissionRequestParam | None
