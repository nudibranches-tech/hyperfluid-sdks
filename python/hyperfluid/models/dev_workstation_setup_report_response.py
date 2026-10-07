# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .setup_outcome import SetupOutcome


@dataclasses.dataclass(kw_only=True)
class DevWorkstationSetupReportResponse(BaseModel):
    """The `DevWorkstationSetupReportResponse` object."""

    outcome: SetupOutcome

    output_truncated: bool

    script_output: list[str]
    """The script's own output for the reported run, oldest first, with the
    log prefix stripped. Capped; `output_truncated` says whether lines were
    dropped."""

    exit_code: int | None = None
    """Exit code parsed from the failure marker, when the run failed."""

    finished_at: str | None = None
    """RFC3339 timestamp of the run's completion/failure marker."""

    message: str | None = None
    """The raw marker line the verdict was derived from."""

    started_at: str | None = None
    """RFC3339 timestamp of the run's start marker."""
