// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    log_investigation_event_masked_total_variant::LogInvestigationEventMaskedTotalVariant,
    log_investigation_event_reconnect_variant::LogInvestigationEventReconnectVariant,
    log_investigation_event_result_variant::LogInvestigationEventResultVariant,
    log_investigation_event_run_status_variant::LogInvestigationEventRunStatusVariant,
    log_investigation_event_step_finished_variant::LogInvestigationEventStepFinishedVariant,
    log_investigation_event_step_started_variant::LogInvestigationEventStepStartedVariant,
    log_investigation_event_user_message_variant::LogInvestigationEventUserMessageVariant,
};
use crate::models::codec;

/// One frame of a run's stream, and one row of its stored event log. `seq` is
/// gapless per run and is the order the events are stored in.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum LogInvestigationEvent {
    RunStatus(LogInvestigationEventRunStatusVariant),
    StepStarted(LogInvestigationEventStepStartedVariant),
    StepFinished(LogInvestigationEventStepFinishedVariant),
    UserMessage(LogInvestigationEventUserMessageVariant),
    MaskedTotal(LogInvestigationEventMaskedTotalVariant),
    Result(LogInvestigationEventResultVariant),
    Reconnect(LogInvestigationEventReconnectVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl LogInvestigationEvent {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::RunStatus(_) => Some("run_status"),
            Self::StepStarted(_) => Some("step_started"),
            Self::StepFinished(_) => Some("step_finished"),
            Self::UserMessage(_) => Some("user_message"),
            Self::MaskedTotal(_) => Some("masked_total"),
            Self::Result(_) => Some("result"),
            Self::Reconnect(_) => Some("reconnect"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<LogInvestigationEventRunStatusVariant> for LogInvestigationEvent {
    fn from(value: LogInvestigationEventRunStatusVariant) -> Self {
        Self::RunStatus(value)
    }
}

impl From<LogInvestigationEventStepStartedVariant> for LogInvestigationEvent {
    fn from(value: LogInvestigationEventStepStartedVariant) -> Self {
        Self::StepStarted(value)
    }
}

impl From<LogInvestigationEventStepFinishedVariant> for LogInvestigationEvent {
    fn from(value: LogInvestigationEventStepFinishedVariant) -> Self {
        Self::StepFinished(value)
    }
}

impl From<LogInvestigationEventUserMessageVariant> for LogInvestigationEvent {
    fn from(value: LogInvestigationEventUserMessageVariant) -> Self {
        Self::UserMessage(value)
    }
}

impl From<LogInvestigationEventMaskedTotalVariant> for LogInvestigationEvent {
    fn from(value: LogInvestigationEventMaskedTotalVariant) -> Self {
        Self::MaskedTotal(value)
    }
}

impl From<LogInvestigationEventResultVariant> for LogInvestigationEvent {
    fn from(value: LogInvestigationEventResultVariant) -> Self {
        Self::Result(value)
    }
}

impl From<LogInvestigationEventReconnectVariant> for LogInvestigationEvent {
    fn from(value: LogInvestigationEventReconnectVariant) -> Self {
        Self::Reconnect(value)
    }
}

impl Serialize for LogInvestigationEvent {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::RunStatus(value) => {
                codec::internally_tagged(serializer, "kind", "run_status", value)
            }
            Self::StepStarted(value) => {
                codec::internally_tagged(serializer, "kind", "step_started", value)
            }
            Self::StepFinished(value) => {
                codec::internally_tagged(serializer, "kind", "step_finished", value)
            }
            Self::UserMessage(value) => {
                codec::internally_tagged(serializer, "kind", "user_message", value)
            }
            Self::MaskedTotal(value) => {
                codec::internally_tagged(serializer, "kind", "masked_total", value)
            }
            Self::Result(value) => codec::internally_tagged(serializer, "kind", "result", value),
            Self::Reconnect(value) => {
                codec::internally_tagged(serializer, "kind", "reconnect", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for LogInvestigationEvent {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "run_status" => Self::RunStatus(codec::from_value(value)?),
            "step_started" => Self::StepStarted(codec::from_value(value)?),
            "step_finished" => Self::StepFinished(codec::from_value(value)?),
            "user_message" => Self::UserMessage(codec::from_value(value)?),
            "masked_total" => Self::MaskedTotal(codec::from_value(value)?),
            "result" => Self::Result(codec::from_value(value)?),
            "reconnect" => Self::Reconnect(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
