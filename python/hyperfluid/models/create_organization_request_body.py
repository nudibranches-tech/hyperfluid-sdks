# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateOrganizationRequestBody(BaseModel):
    """The `CreateOrganizationRequestBody` object."""

    name: str

    slug: str

    quota_profile_slug: str | None | Unset = UNSET


class _CreateOrganizationRequestBodyParamRequired(t.TypedDict):
    name: str

    slug: str


class CreateOrganizationRequestBodyParam(
    _CreateOrganizationRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateOrganizationRequestBody` as a dict, keyed by its JSON names: methods take either."""

    quota_profile_slug: str | None
