// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    message_part_command_report_variant::MessagePartCommandReportVariant,
    message_part_file_variant::MessagePartFileVariant,
    message_part_patch_variant::MessagePartPatchVariant,
    message_part_reasoning_variant::MessagePartReasoningVariant,
    message_part_subagent_report_variant::MessagePartSubagentReportVariant,
    message_part_text_variant::MessagePartTextVariant,
    message_part_tool_variant::MessagePartToolVariant,
};
use crate::models::codec;

/// One renderable piece of an agent turn. opencode emits a rich part stream
/// (prose, reasoning, tool calls, filesystem patches); we surface the agentic
/// ones so the UI can show what the agent DID — files read/edited, commands
/// run, diffs applied — not just its final prose. `kind` is the discriminator.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum MessagePart {
    Text(MessagePartTextVariant),
    Reasoning(MessagePartReasoningVariant),
    Tool(Box<MessagePartToolVariant>),
    SubagentReport(MessagePartSubagentReportVariant),
    CommandReport(MessagePartCommandReportVariant),
    Patch(MessagePartPatchVariant),
    File(MessagePartFileVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl MessagePart {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Text(_) => Some("text"),
            Self::Reasoning(_) => Some("reasoning"),
            Self::Tool(_) => Some("tool"),
            Self::SubagentReport(_) => Some("subagent_report"),
            Self::CommandReport(_) => Some("command_report"),
            Self::Patch(_) => Some("patch"),
            Self::File(_) => Some("file"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<MessagePartTextVariant> for MessagePart {
    fn from(value: MessagePartTextVariant) -> Self {
        Self::Text(value)
    }
}

impl From<MessagePartReasoningVariant> for MessagePart {
    fn from(value: MessagePartReasoningVariant) -> Self {
        Self::Reasoning(value)
    }
}

impl From<MessagePartToolVariant> for MessagePart {
    fn from(value: MessagePartToolVariant) -> Self {
        Self::Tool(Box::new(value))
    }
}

impl From<MessagePartSubagentReportVariant> for MessagePart {
    fn from(value: MessagePartSubagentReportVariant) -> Self {
        Self::SubagentReport(value)
    }
}

impl From<MessagePartCommandReportVariant> for MessagePart {
    fn from(value: MessagePartCommandReportVariant) -> Self {
        Self::CommandReport(value)
    }
}

impl From<MessagePartPatchVariant> for MessagePart {
    fn from(value: MessagePartPatchVariant) -> Self {
        Self::Patch(value)
    }
}

impl From<MessagePartFileVariant> for MessagePart {
    fn from(value: MessagePartFileVariant) -> Self {
        Self::File(value)
    }
}

impl Serialize for MessagePart {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Text(value) => codec::internally_tagged(serializer, "kind", "text", value),
            Self::Reasoning(value) => {
                codec::internally_tagged(serializer, "kind", "reasoning", value)
            }
            Self::Tool(value) => codec::internally_tagged(serializer, "kind", "tool", value),
            Self::SubagentReport(value) => {
                codec::internally_tagged(serializer, "kind", "subagent_report", value)
            }
            Self::CommandReport(value) => {
                codec::internally_tagged(serializer, "kind", "command_report", value)
            }
            Self::Patch(value) => codec::internally_tagged(serializer, "kind", "patch", value),
            Self::File(value) => codec::internally_tagged(serializer, "kind", "file", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for MessagePart {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "text" => Self::Text(codec::from_value(value)?),
            "reasoning" => Self::Reasoning(codec::from_value(value)?),
            "tool" => Self::Tool(codec::from_value(value)?),
            "subagent_report" => Self::SubagentReport(codec::from_value(value)?),
            "command_report" => Self::CommandReport(codec::from_value(value)?),
            "patch" => Self::Patch(codec::from_value(value)?),
            "file" => Self::File(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
