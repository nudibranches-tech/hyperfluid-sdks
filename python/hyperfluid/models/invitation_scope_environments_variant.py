# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InvitationScopeEnvironmentsVariant(BaseModel):
    """1 to 500 environments of the organization."""

    harbor_ids: list[UUID]

    type: t.Literal["environments"] = "environments"


class InvitationScopeEnvironmentsVariantParam(t.TypedDict):
    """The JSON of :class:`InvitationScopeEnvironmentsVariant` as a dict, keyed by its JSON names: methods take either."""

    harbor_ids: list[UUID]

    type: t.Literal["environments"]
