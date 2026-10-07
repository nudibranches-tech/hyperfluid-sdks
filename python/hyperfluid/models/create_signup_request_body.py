# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .intended_use import IntendedUse
    from .requested_size import RequestedSize
    from .requester_kind import RequesterKind


@dataclasses.dataclass(kw_only=True)
class CreateSignupRequestBody(BaseModel):
    """The `CreateSignupRequestBody` object."""

    email: str

    intended_use: IntendedUse

    requested_size: RequestedSize

    requester_kind: RequesterKind

    use_case: str

    organization_name: str | None | Unset = UNSET
    """Company/institution name; expected (but not strictly required) when
    `requester_kind` isn't `personal`."""
