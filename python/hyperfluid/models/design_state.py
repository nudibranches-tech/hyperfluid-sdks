# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .design_finding import DesignFinding
    from .design_render import DesignRender
    from .screen_test import ScreenTest


@dataclasses.dataclass(kw_only=True)
class DesignState(BaseModel):
    """A state of a Screen: how it is reached, its renders, its test and its findings."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "as_": "as",
    }

    findings: list[DesignFinding]

    renders: list[DesignRender]
    """One per width the Screen renders at, widest first."""

    state: str

    as_: str | None = None
    """The Role it is seen as."""

    fail: str | None = None

    given: str | None = None

    test: ScreenTest | None = None
