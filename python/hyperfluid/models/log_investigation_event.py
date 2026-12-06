# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .log_investigation_event_masked_total_variant import (
    LogInvestigationEventMaskedTotalVariant,
)
from .log_investigation_event_reconnect_variant import (
    LogInvestigationEventReconnectVariant,
)
from .log_investigation_event_result_variant import LogInvestigationEventResultVariant
from .log_investigation_event_run_status_variant import (
    LogInvestigationEventRunStatusVariant,
)
from .log_investigation_event_step_finished_variant import (
    LogInvestigationEventStepFinishedVariant,
)
from .log_investigation_event_step_started_variant import (
    LogInvestigationEventStepStartedVariant,
)
from .log_investigation_event_user_message_variant import (
    LogInvestigationEventUserMessageVariant,
)

LogInvestigationEvent: t.TypeAlias = t.Annotated[
    LogInvestigationEventRunStatusVariant
    | LogInvestigationEventStepStartedVariant
    | LogInvestigationEventStepFinishedVariant
    | LogInvestigationEventUserMessageVariant
    | LogInvestigationEventMaskedTotalVariant
    | LogInvestigationEventResultVariant
    | LogInvestigationEventReconnectVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "run_status": LogInvestigationEventRunStatusVariant,
            "step_started": LogInvestigationEventStepStartedVariant,
            "step_finished": LogInvestigationEventStepFinishedVariant,
            "user_message": LogInvestigationEventUserMessageVariant,
            "masked_total": LogInvestigationEventMaskedTotalVariant,
            "result": LogInvestigationEventResultVariant,
            "reconnect": LogInvestigationEventReconnectVariant,
        },
    ),
]
"""One frame of a run's stream, and one row of its stored event log. `seq` is
gapless per run and is the order the events are stored in.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""
