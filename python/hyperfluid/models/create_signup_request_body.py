# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .intended_use import IntendedUse, IntendedUseLiteral
    from .requested_size import RequestedSize, RequestedSizeLiteral
    from .requester_kind import RequesterKind, RequesterKindLiteral


@dataclasses.dataclass(kw_only=True)
class CreateSignupRequestBody(BaseModel):
    """The `CreateSignupRequestBody` object."""

    email: str

    intended_use: IntendedUse | IntendedUseLiteral

    requested_size: RequestedSize | RequestedSizeLiteral

    requester_kind: RequesterKind | RequesterKindLiteral

    use_case: str

    organization_name: str | None | Unset = UNSET
    """Company/institution name; expected (but not strictly required) when
    `requester_kind` isn't `personal`."""


class _CreateSignupRequestBodyParamRequired(t.TypedDict):
    email: str

    intended_use: IntendedUse | IntendedUseLiteral

    requested_size: RequestedSize | RequestedSizeLiteral

    requester_kind: RequesterKind | RequesterKindLiteral

    use_case: str


class CreateSignupRequestBodyParam(_CreateSignupRequestBodyParamRequired, total=False):
    """The JSON of :class:`CreateSignupRequestBody` as a dict, keyed by its JSON names: methods take either."""

    organization_name: str | None
    """Company/institution name; expected (but not strictly required) when
    `requester_kind` isn't `personal`."""
