// this file is @generated

/// One capability, as a client lists it.
#[derive(Clone, Debug, PartialEq)]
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

impl crate::models::codec::Decode for AiAgentCapabilityResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("capability")?;
        let field_1 = fields.required("default_enabled")?;
        let field_2 = fields.required("description")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("needs_data_source")?;
        let field_5 = fields.required("preamble")?;
        let field_6 = fields.required("tools")?;
        let rest = fields.rest()?;
        Ok(Self {
            capability: field_0,
            default_enabled: field_1,
            description: field_2,
            name: field_3,
            needs_data_source: field_4,
            preamble: field_5,
            tools: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentCapabilityResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("capability", &self.capability)?;
        out.put("default_enabled", &self.default_enabled)?;
        out.put("description", &self.description)?;
        out.put("name", &self.name)?;
        out.put("needs_data_source", &self.needs_data_source)?;
        out.put("preamble", &self.preamble)?;
        out.put("tools", &self.tools)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentCapabilityResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentCapabilityResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
