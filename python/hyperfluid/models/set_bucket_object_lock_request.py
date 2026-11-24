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
class SetBucketObjectLockRequest(BaseModel):
    """The `SetBucketObjectLockRequest` object."""

    default_retention: (
        DefaultRetentionInput | DefaultRetentionInputParam | None | Unset
    ) = UNSET


class SetBucketObjectLockRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`SetBucketObjectLockRequest` as a dict, keyed by its JSON names: methods take either."""

    default_retention: DefaultRetentionInput | DefaultRetentionInputParam | None
