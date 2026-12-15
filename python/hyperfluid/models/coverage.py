# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Coverage(BaseModel):
    """ "Examples passing p / n": how many Examples the latest evidence at the Spec version (the
    version's Build tests and the Staging checks) passes, fails, or never ran; beside it, the
    Rules no Example exercises and no hook enforces, and the Access entries nothing enforces."""

    access_not_enforced: int

    examples: int

    failing: int

    not_tested: int

    passing: int

    rules_not_covered: int
