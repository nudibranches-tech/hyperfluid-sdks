# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .mirror_image_body import MirrorImageBody, MirrorImageBodyParam


@dataclasses.dataclass(kw_only=True)
class MirrorBody(BaseModel):
    """The pre-sync of pinned images."""

    images: t.Sequence[MirrorImageBody | MirrorImageBodyParam]

    schedule: str | None | Unset = UNSET
    """5-field cron expression (UTC). Absent: the platform's default cadence."""


class _MirrorBodyParamRequired(t.TypedDict):
    images: t.Sequence[MirrorImageBody | MirrorImageBodyParam]


class MirrorBodyParam(_MirrorBodyParamRequired, total=False):
    """The JSON of :class:`MirrorBody` as a dict, keyed by its JSON names: methods take either."""

    schedule: str | None
    """5-field cron expression (UTC). Absent: the platform's default cadence."""
