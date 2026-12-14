# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .progress_event_created_variant import ProgressEventCreatedVariant
from .progress_event_done_variant import ProgressEventDoneVariant
from .progress_event_failed_variant import ProgressEventFailedVariant
from .progress_event_started_variant import ProgressEventStartedVariant
from .progress_event_step_variant import ProgressEventStepVariant
from .progress_event_steps_variant import ProgressEventStepsVariant

ProgressEvent: t.TypeAlias = t.Annotated[
    ProgressEventStepsVariant
    | ProgressEventStepVariant
    | ProgressEventCreatedVariant
    | ProgressEventStartedVariant
    | ProgressEventDoneVariant
    | ProgressEventFailedVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "steps": ProgressEventStepsVariant,
            "step": ProgressEventStepVariant,
            "created": ProgressEventCreatedVariant,
            "started": ProgressEventStartedVariant,
            "done": ProgressEventDoneVariant,
            "failed": ProgressEventFailedVariant,
        },
    ),
]
"""One event of a long action (`text/event-stream`, the event's JSON in `data:`).

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
