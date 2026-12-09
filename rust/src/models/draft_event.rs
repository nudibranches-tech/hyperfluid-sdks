// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    draft_event_capability_variant::DraftEventCapabilityVariant,
    draft_event_done_variant::DraftEventDoneVariant,
    draft_event_entity_variant::DraftEventEntityVariant,
    draft_event_error_variant::DraftEventErrorVariant,
    draft_event_field_variant::DraftEventFieldVariant,
    draft_event_hook_variant::DraftEventHookVariant,
    draft_event_item_variant::DraftEventItemVariant,
    draft_event_journey_variant::DraftEventJourneyVariant,
    draft_event_question_variant::DraftEventQuestionVariant,
    draft_event_role_variant::DraftEventRoleVariant,
    draft_event_screen_variant::DraftEventScreenVariant,
    draft_event_state_machine_variant::DraftEventStateMachineVariant,
    draft_event_task_variant::DraftEventTaskVariant,
    draft_event_term_variant::DraftEventTermVariant,
    draft_event_version_variant::DraftEventVersionVariant,
};
use crate::models::codec;

/// One event of a streamed draft (`text/event-stream`, the event's JSON in `data:`).
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum DraftEvent {
    Capability(DraftEventCapabilityVariant),
    Item(DraftEventItemVariant),
    Entity(DraftEventEntityVariant),
    Field(DraftEventFieldVariant),
    StateMachine(DraftEventStateMachineVariant),
    Hook(DraftEventHookVariant),
    Role(DraftEventRoleVariant),
    Term(DraftEventTermVariant),
    Screen(DraftEventScreenVariant),
    Journey(DraftEventJourneyVariant),
    Question(DraftEventQuestionVariant),
    Version(DraftEventVersionVariant),
    Task(DraftEventTaskVariant),
    Done(DraftEventDoneVariant),
    Error(DraftEventErrorVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl DraftEvent {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Capability(_) => Some("capability"),
            Self::Item(_) => Some("item"),
            Self::Entity(_) => Some("entity"),
            Self::Field(_) => Some("field"),
            Self::StateMachine(_) => Some("state_machine"),
            Self::Hook(_) => Some("hook"),
            Self::Role(_) => Some("role"),
            Self::Term(_) => Some("term"),
            Self::Screen(_) => Some("screen"),
            Self::Journey(_) => Some("journey"),
            Self::Question(_) => Some("question"),
            Self::Version(_) => Some("version"),
            Self::Task(_) => Some("task"),
            Self::Done(_) => Some("done"),
            Self::Error(_) => Some("error"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<DraftEventCapabilityVariant> for DraftEvent {
    fn from(value: DraftEventCapabilityVariant) -> Self {
        Self::Capability(value)
    }
}

impl From<DraftEventItemVariant> for DraftEvent {
    fn from(value: DraftEventItemVariant) -> Self {
        Self::Item(value)
    }
}

impl From<DraftEventEntityVariant> for DraftEvent {
    fn from(value: DraftEventEntityVariant) -> Self {
        Self::Entity(value)
    }
}

impl From<DraftEventFieldVariant> for DraftEvent {
    fn from(value: DraftEventFieldVariant) -> Self {
        Self::Field(value)
    }
}

impl From<DraftEventStateMachineVariant> for DraftEvent {
    fn from(value: DraftEventStateMachineVariant) -> Self {
        Self::StateMachine(value)
    }
}

impl From<DraftEventHookVariant> for DraftEvent {
    fn from(value: DraftEventHookVariant) -> Self {
        Self::Hook(value)
    }
}

impl From<DraftEventRoleVariant> for DraftEvent {
    fn from(value: DraftEventRoleVariant) -> Self {
        Self::Role(value)
    }
}

impl From<DraftEventTermVariant> for DraftEvent {
    fn from(value: DraftEventTermVariant) -> Self {
        Self::Term(value)
    }
}

impl From<DraftEventScreenVariant> for DraftEvent {
    fn from(value: DraftEventScreenVariant) -> Self {
        Self::Screen(value)
    }
}

impl From<DraftEventJourneyVariant> for DraftEvent {
    fn from(value: DraftEventJourneyVariant) -> Self {
        Self::Journey(value)
    }
}

impl From<DraftEventQuestionVariant> for DraftEvent {
    fn from(value: DraftEventQuestionVariant) -> Self {
        Self::Question(value)
    }
}

impl From<DraftEventVersionVariant> for DraftEvent {
    fn from(value: DraftEventVersionVariant) -> Self {
        Self::Version(value)
    }
}

impl From<DraftEventTaskVariant> for DraftEvent {
    fn from(value: DraftEventTaskVariant) -> Self {
        Self::Task(value)
    }
}

impl From<DraftEventDoneVariant> for DraftEvent {
    fn from(value: DraftEventDoneVariant) -> Self {
        Self::Done(value)
    }
}

impl From<DraftEventErrorVariant> for DraftEvent {
    fn from(value: DraftEventErrorVariant) -> Self {
        Self::Error(value)
    }
}

impl Serialize for DraftEvent {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Capability(value) => {
                codec::internally_tagged(serializer, "type", "capability", value)
            }
            Self::Item(value) => codec::internally_tagged(serializer, "type", "item", value),
            Self::Entity(value) => codec::internally_tagged(serializer, "type", "entity", value),
            Self::Field(value) => codec::internally_tagged(serializer, "type", "field", value),
            Self::StateMachine(value) => {
                codec::internally_tagged(serializer, "type", "state_machine", value)
            }
            Self::Hook(value) => codec::internally_tagged(serializer, "type", "hook", value),
            Self::Role(value) => codec::internally_tagged(serializer, "type", "role", value),
            Self::Term(value) => codec::internally_tagged(serializer, "type", "term", value),
            Self::Screen(value) => codec::internally_tagged(serializer, "type", "screen", value),
            Self::Journey(value) => codec::internally_tagged(serializer, "type", "journey", value),
            Self::Question(value) => {
                codec::internally_tagged(serializer, "type", "question", value)
            }
            Self::Version(value) => codec::internally_tagged(serializer, "type", "version", value),
            Self::Task(value) => codec::internally_tagged(serializer, "type", "task", value),
            Self::Done(value) => codec::internally_tagged(serializer, "type", "done", value),
            Self::Error(value) => codec::internally_tagged(serializer, "type", "error", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for DraftEvent {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "capability" => Self::Capability(codec::from_value(value)?),
            "item" => Self::Item(codec::from_value(value)?),
            "entity" => Self::Entity(codec::from_value(value)?),
            "field" => Self::Field(codec::from_value(value)?),
            "state_machine" => Self::StateMachine(codec::from_value(value)?),
            "hook" => Self::Hook(codec::from_value(value)?),
            "role" => Self::Role(codec::from_value(value)?),
            "term" => Self::Term(codec::from_value(value)?),
            "screen" => Self::Screen(codec::from_value(value)?),
            "journey" => Self::Journey(codec::from_value(value)?),
            "question" => Self::Question(codec::from_value(value)?),
            "version" => Self::Version(codec::from_value(value)?),
            "task" => Self::Task(codec::from_value(value)?),
            "done" => Self::Done(codec::from_value(value)?),
            "error" => Self::Error(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
