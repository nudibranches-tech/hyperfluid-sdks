// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::inbound_email_source_config_imap_variant::InboundEmailSourceConfigImapVariant;
use crate::models::codec;

/// Transport-agnostic inbound email source configuration.
/// The transport variant determines how emails are physically received.
///
/// Variants are told apart by `transport`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum InboundEmailSourceConfig {
    Imap(Box<InboundEmailSourceConfigImapVariant>),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl InboundEmailSourceConfig {
    /// The `transport` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Imap(_) => Some("imap"),
            Self::Unknown(value) => value.get("transport")?.as_str(),
        }
    }
}

impl From<InboundEmailSourceConfigImapVariant> for InboundEmailSourceConfig {
    fn from(value: InboundEmailSourceConfigImapVariant) -> Self {
        Self::Imap(Box::new(value))
    }
}

impl Serialize for InboundEmailSourceConfig {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Imap(value) => codec::internally_tagged(serializer, "transport", "imap", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for InboundEmailSourceConfig {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "transport")?;
        Ok(match tag.as_str() {
            "imap" => Self::Imap(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
