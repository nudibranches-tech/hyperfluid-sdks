# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .default_retention_input import (
        DefaultRetentionInput,
        DefaultRetentionInputParam,
    )


@dataclasses.dataclass(kw_only=True)
class ObjectLockInput(BaseModel):
    """Object Lock at creation. Present: the bucket is created locked, forever,
    with versioning enabled."""

    default_retention: (
        DefaultRetentionInput | DefaultRetentionInputParam | None | Unset
    ) = UNSET


class ObjectLockInputParam(t.TypedDict, total=False):
    """The JSON of :class:`ObjectLockInput` as a dict, keyed by its JSON names: methods take either."""

    default_retention: DefaultRetentionInput | DefaultRetentionInputParam | None
