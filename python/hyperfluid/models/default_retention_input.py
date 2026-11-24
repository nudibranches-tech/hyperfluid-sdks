# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .object_lock_mode_input import ObjectLockModeInput, ObjectLockModeInputLiteral


@dataclasses.dataclass(kw_only=True)
class DefaultRetentionInput(BaseModel):
    """A bucket's default retention: a mode and exactly one of `days` (1 to
    3650) or `years` (1 to 10)."""

    mode: ObjectLockModeInput

    days: int | None = None

    years: int | None = None


class _DefaultRetentionInputParamRequired(t.TypedDict):
    mode: ObjectLockModeInput | ObjectLockModeInputLiteral


class DefaultRetentionInputParam(_DefaultRetentionInputParamRequired, total=False):
    """The JSON of :class:`DefaultRetentionInput` as a dict, keyed by its JSON names: methods take either."""

    days: int | None

    years: int | None
