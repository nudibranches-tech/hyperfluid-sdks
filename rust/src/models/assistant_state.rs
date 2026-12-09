// this file is @generated
use super::assistant_state_kind::AssistantStateKind;

/// The Assistant's part of a describe Change, as the page shows it at work.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AssistantState {
    pub error: Option<String>,

    /// The files it reads, from the repository root.
    pub files: Option<Vec<String>>,

    /// What it proposed so far.
    pub proposals: Option<i32>,

    /// Lines it wrote that are no proposal, each with why.
    pub refused: Option<Vec<String>>,

    pub since: Option<chrono::DateTime<chrono::Utc>>,

    pub state: AssistantStateKind,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AssistantState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(state: impl Into<AssistantStateKind>) -> Self {
        Self {
            error: None,
            files: None,
            proposals: None,
            refused: None,
            since: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AssistantState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("error")?;
        let field_1 = fields.optional("files")?;
        let field_2 = fields.optional("proposals")?;
        let field_3 = fields.optional("refused")?;
        let field_4 = fields.optional("since")?;
        let field_5 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            error: field_0,
            files: field_1,
            proposals: field_2,
            refused: field_3,
            since: field_4,
            state: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AssistantState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "files", &self.files)?;
        crate::models::codec::put_some(out, "proposals", &self.proposals)?;
        crate::models::codec::put_some(out, "refused", &self.refused)?;
        crate::models::codec::put_some(out, "since", &self.since)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AssistantState {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AssistantState {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
