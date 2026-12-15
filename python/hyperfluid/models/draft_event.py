# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .draft_event_capability_variant import DraftEventCapabilityVariant
from .draft_event_done_variant import DraftEventDoneVariant
from .draft_event_entity_variant import DraftEventEntityVariant
from .draft_event_error_variant import DraftEventErrorVariant
from .draft_event_field_variant import DraftEventFieldVariant
from .draft_event_hook_variant import DraftEventHookVariant
from .draft_event_item_variant import DraftEventItemVariant
from .draft_event_journey_variant import DraftEventJourneyVariant
from .draft_event_question_variant import DraftEventQuestionVariant
from .draft_event_role_variant import DraftEventRoleVariant
from .draft_event_screen_variant import DraftEventScreenVariant
from .draft_event_state_machine_variant import DraftEventStateMachineVariant
from .draft_event_task_variant import DraftEventTaskVariant
from .draft_event_term_variant import DraftEventTermVariant
from .draft_event_version_variant import DraftEventVersionVariant

DraftEvent: t.TypeAlias = t.Annotated[
    DraftEventCapabilityVariant
    | DraftEventItemVariant
    | DraftEventEntityVariant
    | DraftEventFieldVariant
    | DraftEventStateMachineVariant
    | DraftEventHookVariant
    | DraftEventRoleVariant
    | DraftEventTermVariant
    | DraftEventScreenVariant
    | DraftEventJourneyVariant
    | DraftEventQuestionVariant
    | DraftEventVersionVariant
    | DraftEventTaskVariant
    | DraftEventDoneVariant
    | DraftEventErrorVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "capability": DraftEventCapabilityVariant,
            "item": DraftEventItemVariant,
            "entity": DraftEventEntityVariant,
            "field": DraftEventFieldVariant,
            "state_machine": DraftEventStateMachineVariant,
            "hook": DraftEventHookVariant,
            "role": DraftEventRoleVariant,
            "term": DraftEventTermVariant,
            "screen": DraftEventScreenVariant,
            "journey": DraftEventJourneyVariant,
            "question": DraftEventQuestionVariant,
            "version": DraftEventVersionVariant,
            "task": DraftEventTaskVariant,
            "done": DraftEventDoneVariant,
            "error": DraftEventErrorVariant,
        },
    ),
]
"""One event of a streamed draft (`text/event-stream`, the event's JSON in `data:`).

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
