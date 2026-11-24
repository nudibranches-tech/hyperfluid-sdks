# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .red_team_finding_confirmed_variant import RedTeamFindingConfirmedVariant
from .red_team_finding_needs_validation_variant import (
    RedTeamFindingNeedsValidationVariant,
)
from .red_team_finding_rejected_variant import RedTeamFindingRejectedVariant

RedTeamFinding: t.TypeAlias = t.Annotated[
    RedTeamFindingConfirmedVariant
    | RedTeamFindingNeedsValidationVariant
    | RedTeamFindingRejectedVariant
    | UnknownVariant,
    Discriminator(
        "verdict",
        {
            "confirmed": RedTeamFindingConfirmedVariant,
            "needs_validation": RedTeamFindingNeedsValidationVariant,
            "rejected": RedTeamFindingRejectedVariant,
        },
    ),
]
"""One record of `findings.json`, keyed by its `verdict`.

Told apart by `verdict`; a variant this SDK version does not know is an `UnknownVariant`."""
