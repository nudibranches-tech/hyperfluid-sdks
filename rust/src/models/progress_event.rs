// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    progress_event_created_variant::ProgressEventCreatedVariant,
    progress_event_done_variant::ProgressEventDoneVariant,
    progress_event_failed_variant::ProgressEventFailedVariant,
    progress_event_started_variant::ProgressEventStartedVariant,
    progress_event_step_variant::ProgressEventStepVariant,
    progress_event_steps_variant::ProgressEventStepsVariant,
};
use crate::models::codec;

/// One event of a long action (`text/event-stream`, the event's JSON in `data:`).
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum ProgressEvent {
    Steps(ProgressEventStepsVariant),
    Step(ProgressEventStepVariant),
    Created(Box<ProgressEventCreatedVariant>),
    Started(Box<ProgressEventStartedVariant>),
    Done(ProgressEventDoneVariant),
    Failed(ProgressEventFailedVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl ProgressEvent {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Steps(_) => Some("steps"),
            Self::Step(_) => Some("step"),
            Self::Created(_) => Some("created"),
            Self::Started(_) => Some("started"),
            Self::Done(_) => Some("done"),
            Self::Failed(_) => Some("failed"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<ProgressEventStepsVariant> for ProgressEvent {
    fn from(value: ProgressEventStepsVariant) -> Self {
        Self::Steps(value)
    }
}

impl From<ProgressEventStepVariant> for ProgressEvent {
    fn from(value: ProgressEventStepVariant) -> Self {
        Self::Step(value)
    }
}

impl From<ProgressEventCreatedVariant> for ProgressEvent {
    fn from(value: ProgressEventCreatedVariant) -> Self {
        Self::Created(Box::new(value))
    }
}

impl From<ProgressEventStartedVariant> for ProgressEvent {
    fn from(value: ProgressEventStartedVariant) -> Self {
        Self::Started(Box::new(value))
    }
}

impl From<ProgressEventDoneVariant> for ProgressEvent {
    fn from(value: ProgressEventDoneVariant) -> Self {
        Self::Done(value)
    }
}

impl From<ProgressEventFailedVariant> for ProgressEvent {
    fn from(value: ProgressEventFailedVariant) -> Self {
        Self::Failed(value)
    }
}

impl Serialize for ProgressEvent {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Steps(value) => codec::internally_tagged(serializer, "type", "steps", value),
            Self::Step(value) => codec::internally_tagged(serializer, "type", "step", value),
            Self::Created(value) => codec::internally_tagged(serializer, "type", "created", value),
            Self::Started(value) => codec::internally_tagged(serializer, "type", "started", value),
            Self::Done(value) => codec::internally_tagged(serializer, "type", "done", value),
            Self::Failed(value) => codec::internally_tagged(serializer, "type", "failed", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for ProgressEvent {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "steps" => Self::Steps(codec::from_value(value)?),
            "step" => Self::Step(codec::from_value(value)?),
            "created" => Self::Created(codec::from_value(value)?),
            "started" => Self::Started(codec::from_value(value)?),
            "done" => Self::Done(codec::from_value(value)?),
            "failed" => Self::Failed(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
