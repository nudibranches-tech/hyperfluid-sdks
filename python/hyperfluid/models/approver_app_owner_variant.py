# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ApproverAppOwnerVariant(BaseModel):
    """The app's owner team, the version's writers excluded."""

    type: t.Literal["app_owner"] = "app_owner"


class ApproverAppOwnerVariantParam(t.TypedDict):
    """The JSON of :class:`ApproverAppOwnerVariant` as a dict, keyed by its JSON names: methods take either."""

    type: t.Literal["app_owner"]
