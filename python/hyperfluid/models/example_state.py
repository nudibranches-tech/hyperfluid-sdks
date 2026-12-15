# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .check_state import CheckState
    from .example_check import ExampleCheck
    from .example_evidence import ExampleEvidence
    from .example_test import ExampleTest


@dataclasses.dataclass(kw_only=True)
class ExampleState(BaseModel):
    """What the runs say about one Example of a Spec version."""

    evidence: ExampleEvidence

    id: str

    state: CheckState

    check: ExampleCheck | None = None

    release: int | None = None
    """The release of Preview the run was made against."""

    test: ExampleTest | None = None
