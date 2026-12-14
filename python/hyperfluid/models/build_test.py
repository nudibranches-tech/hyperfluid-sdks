# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .build_test_state import BuildTestState


@dataclasses.dataclass(kw_only=True)
class BuildTest(BaseModel):
    """One test the `test` command ran. `item_keys` are the Spec items its name binds it to
    (`test_e9_…` proves the Example `e9`, `test_r5_…` the Rule `r5`), resolved through the Spec
    at the built commit when the Build is read."""

    name: str

    state: BuildTestState

    duration_ms: int | None = None
    """How long it ran, when the report says (`--durations`)."""

    item_keys: list[str] | None = None

    log_line: int | None = None
    """The line (from 1) of the Build's kept log that reports it."""

    output: str | None = None
    """What the report printed about it (the traceback and assertion of a failure), cut to
    [`TEST_OUTPUT_MAX`]."""
