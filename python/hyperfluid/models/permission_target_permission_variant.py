# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PermissionTargetPermissionVariant(BaseModel):
    """One catalog permission, by key (`secret:read`)."""

    key: str

    type: t.Literal["permission"] = "permission"


class PermissionTargetPermissionVariantParam(t.TypedDict):
    """The JSON of :class:`PermissionTargetPermissionVariant` as a dict, keyed by its JSON names: methods take either."""

    key: str

    type: t.Literal["permission"]
