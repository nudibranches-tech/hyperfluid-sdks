// this file is @generated
use serde::{Deserialize, Serialize};

/// One capability, as a client lists it.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiAgentCapabilityResponse {
    /// The word a user and the CLI use for it (`documents`, `platform-ops`), and the
    /// value to send as `speciality` when creating it. Named for what a user is
    /// choosing rather than for the CR field it lands in.
    pub capability: String,

    /// Whether a client should offer it pre-selected: an agent with no capability
    /// registers no dispatch tool and can answer nothing at all.
    pub default_enabled: bool,

    /// One line for a client with no copy of its own. English: a client that
    /// translates its own copy (the console) uses that instead.
    pub description: String,

    /// What the capability is called, and what a correspondent sees when it answers
    /// their mail (#3479). Not translated, on purpose — a name that changed with the
    /// locale of whoever created the agent would make that attribution unstable.
    pub name: String,

    /// Whether this capability answers from a data source, so a client knows to ask
    /// for one. A `documents` capability created without a dock says "I could not
    /// find anything", which is indistinguishable from an empty corpus.
    pub needs_data_source: bool,

    /// The instructions this capability runs with, before the user's own mission is
    /// layered on top. Read-only, and returned for transparency rather than for a
    /// client to echo: `create` composes it, and a caller that sends its own is
    /// taken at its word — which is how the two would drift apart.
    pub preamble: String,

    /// The commands and tools this capability is given. Informational — `create`
    /// fills it in — but worth showing: it is the difference between what two
    /// capabilities can actually do.
    pub tools: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentCapabilityResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capability: impl Into<String>,
        default_enabled: bool,
        description: impl Into<String>,
        name: impl Into<String>,
        needs_data_source: bool,
        preamble: impl Into<String>,
        tools: Vec<String>,
    ) -> Self {
        Self {
            capability: capability.into(),
            default_enabled,
            description: description.into(),
            name: name.into(),
            needs_data_source,
            preamble: preamble.into(),
            tools,
            extra: serde_json::Map::new(),
        }
    }
}
