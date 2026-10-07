# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .pr_checks import PrChecks


@dataclasses.dataclass(kw_only=True)
class PrSummary(BaseModel):
    """The `PrSummary` object."""

    checks: PrChecks

    from_workstation: bool
    """Whether this PR was opened from a Hyperfluid workstation (branch prefix
    `hf/`), so the UI can surface "your" PRs first."""

    head_ref: str
    """Source branch (`headRefName`)."""

    number: int

    state: str
    """`OPEN`, `MERGED`, or `CLOSED`: GitHub's uppercase state, which the other
    providers' arms map onto so the UI reads one vocabulary. A GitLab merge
    request GitLab is merging right now (`locked`) reports `OPEN`."""

    title: str

    url: str
