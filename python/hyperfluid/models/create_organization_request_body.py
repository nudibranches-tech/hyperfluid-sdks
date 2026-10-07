# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateOrganizationRequestBody(BaseModel):
    """The `CreateOrganizationRequestBody` object."""

    name: str

    slug: str

    quota_profile_slug: str | None | Unset = UNSET
