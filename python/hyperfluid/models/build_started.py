# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .build_view import BuildView
    from .run_view import RunView


@dataclasses.dataclass(kw_only=True)
class BuildStarted(BaseModel):
    """What a press of Build started: a run of the Builder, or, when no AI Task is left to run, the
    Build of the head."""

    build: BuildView | None = None

    run: RunView | None = None
