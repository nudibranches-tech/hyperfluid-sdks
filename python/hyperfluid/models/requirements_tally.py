# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RequirementsTally(BaseModel):
    """The evidence a release holds for its Spec's Examples, counted from what was recorded, never
    assumed. A count that was not recorded is absent (the console shows "—"), never 0 and never
    "all"."""

    accepted_unchecked: int | None = None
    """Examples the sign-off accepted without a check; absent before the sign-off."""

    checked_on_staging: int | None = None
    """Examples a Staging check ran against this release, and how many of them passed; absent when
    no run of this release was recorded."""

    examples: int | None = None
    """The Examples of the Spec version the release is made of."""

    passing_on_staging: int | None = None

    passing_tests: int | None = None
    """Examples with a passing test in the release's Build (W1-C binds tests to Examples; absent
    until then)."""
