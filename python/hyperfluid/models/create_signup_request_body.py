# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateSignupRequestBody(BaseModel):
    """The answers of the public signup form, checked against the signup page
    settings: a required field must be answered, an optional one may be left
    out, and a hidden one is ignored."""

    email: str

    requested_size: str
    """The `key` of one of the size options the signup page settings offer."""

    intended_use: str | None | Unset = UNSET
    """The `key` of one of the "trial use" options the settings offer."""

    organization_name: str | None | Unset = UNSET
    """Required (at most 128 characters) when the chosen requester kind asks
    for an organization name; ignored otherwise."""

    requester_kind: str | None | Unset = UNSET
    """The `key` of one of the "signing up as" options the settings offer."""

    use_case: str | None | Unset = UNSET
    """At most 2000 characters."""


class _CreateSignupRequestBodyParamRequired(t.TypedDict):
    email: str

    requested_size: str
    """The `key` of one of the size options the signup page settings offer."""


class CreateSignupRequestBodyParam(_CreateSignupRequestBodyParamRequired, total=False):
    """The JSON of :class:`CreateSignupRequestBody` as a dict, keyed by its JSON names: methods take either."""

    intended_use: str | None
    """The `key` of one of the "trial use" options the settings offer."""

    organization_name: str | None
    """Required (at most 128 characters) when the chosen requester kind asks
    for an organization name; ignored otherwise."""

    requester_kind: str | None
    """The `key` of one of the "signing up as" options the settings offer."""

    use_case: str | None
    """At most 2000 characters."""
