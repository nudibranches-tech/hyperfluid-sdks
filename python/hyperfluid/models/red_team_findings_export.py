# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_exported_run import RedTeamExportedRun
    from .red_team_finding_response import RedTeamFindingResponse


@dataclasses.dataclass(kw_only=True)
class RedTeamFindingsExport(BaseModel):
    """`GET …/export/findings`: every stored record of the run, the three
    verdicts included, with the identity each tracked one is linked to."""

    findings: list[RedTeamFindingResponse]

    format: str
    """Always `hyperfluid.red_team.findings`."""

    method: str
    """The method (ADR-0066 Licence): the skill, its licence and commit."""

    run: RedTeamExportedRun

    version: int
    """The version of this format: 1."""
