// this file is @generated

/// The prompt to place in the workstation chat's composer (never sent by
/// the console). Markdown: the console's instructions, then every string the
/// audit wrote in one fenced code block whose fence no text inside can
/// close, so the chat renders it as text.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamHandoffPromptResponse {
    pub finding_id: uuid::Uuid,

    pub prompt: String,

    pub run_id: uuid::Uuid,

    pub workstation_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamHandoffPromptResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        finding_id: uuid::Uuid,
        prompt: impl Into<String>,
        run_id: uuid::Uuid,
        workstation_id: uuid::Uuid,
    ) -> Self {
        Self {
            finding_id,
            prompt: prompt.into(),
            run_id,
            workstation_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamHandoffPromptResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("finding_id")?;
        let field_1 = fields.required("prompt")?;
        let field_2 = fields.required("run_id")?;
        let field_3 = fields.required("workstation_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            finding_id: field_0,
            prompt: field_1,
            run_id: field_2,
            workstation_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamHandoffPromptResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("finding_id", &self.finding_id)?;
        out.put("prompt", &self.prompt)?;
        out.put("run_id", &self.run_id)?;
        out.put("workstation_id", &self.workstation_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamHandoffPromptResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamHandoffPromptResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
