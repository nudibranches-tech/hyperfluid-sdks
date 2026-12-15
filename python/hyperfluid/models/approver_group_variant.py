# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ApproverGroupVariant(BaseModel):
    """A team of the organization: a member who did not write the version approves."""

    group_id: UUID

    type: t.Literal["group"] = "group"


class ApproverGroupVariantParam(t.TypedDict):
    """The JSON of :class:`ApproverGroupVariant` as a dict, keyed by its JSON names: methods take either."""

    group_id: UUID

    type: t.Literal["group"]
