# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .log_investigation_result_found_variant import LogInvestigationResultFoundVariant
from .log_investigation_result_inconclusive_variant import (
    LogInvestigationResultInconclusiveVariant,
)

LogInvestigationResult: t.TypeAlias = t.Annotated[
    LogInvestigationResultFoundVariant
    | LogInvestigationResultInconclusiveVariant
    | UnknownVariant,
    Discriminator(
        "outcome",
        {
            "found": LogInvestigationResultFoundVariant,
            "inconclusive": LogInvestigationResultInconclusiveVariant,
        },
    ),
]
"""How a turn ends. An invalid terminal call goes back to the model as a tool
error and costs a step.

Told apart by `outcome`; a variant this SDK version does not know is an `UnknownVariant`."""
