# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InvitationScopeOrganizationVariant(BaseModel):
    """The `InvitationScopeOrganizationVariant` object."""

    type: t.Literal["organization"] = "organization"


class InvitationScopeOrganizationVariantParam(t.TypedDict):
    """The JSON of :class:`InvitationScopeOrganizationVariant` as a dict, keyed by its JSON names: methods take either."""

    type: t.Literal["organization"]
