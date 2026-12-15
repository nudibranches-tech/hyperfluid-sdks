# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .build_started import BuildStarted


@dataclasses.dataclass(kw_only=True)
class ProgressEventStartedVariant(BaseModel):
    """The Builder, or the build of the app, was started."""

    started: BuildStarted

    type: t.Literal["started"] = "started"
