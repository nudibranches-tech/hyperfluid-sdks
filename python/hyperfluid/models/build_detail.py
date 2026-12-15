# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .build_view import BuildView
    from .log_section import LogSection
    from .tested_item import TestedItem


@dataclasses.dataclass(kw_only=True)
class BuildDetail(BaseModel):
    """A Build as the Code tab and the test drawer show it: its tests bound to the Spec items they
    prove, and what of its log the console keeps."""

    build: BuildView

    issues: list[str]
    """What went wrong reading the Spec at the built commit (the tests then stay unbound)."""

    items: list[TestedItem]
    """The items the tests' names bind to."""

    log_sections: list[LogSection]
    """The kept log's sections; empty when the console kept no log of this Build."""

    log_lines: int | None = None
    """How many lines the kept log has; `None` when the console kept none."""
