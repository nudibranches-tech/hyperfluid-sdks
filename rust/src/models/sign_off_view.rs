// this file is @generated

/// The release sign-off (ADR-0060 D13.5, "Validation" on the canvas): an approval of layer
/// `release` on its `content_hash`, given while it runs on Staging. It may accept known failures.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SignOffView {
    /// The failing Examples the sign-off accepts ("1 failing: E-12, fix in C-215").
    pub accepted_failing: Vec<String>,

    /// The Examples no Staging check ran, accepted explicitly by the person who signed off
    /// (decision D9 of the UX revision).
    pub accepted_unchecked: Option<Vec<String>>,

    pub at: chrono::DateTime<chrono::Utc>,

    pub by: uuid::Uuid,

    pub checked: Option<i32>,

    pub content_hash: String,

    /// The Examples of the release, and how many a Staging check ran, when the sign-off was given.
    pub examples: Option<i32>,

    /// Given under Solo: no second person was asked for.
    pub no_second_person: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignOffView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        accepted_failing: Vec<String>,
        at: chrono::DateTime<chrono::Utc>,
        by: uuid::Uuid,
        content_hash: impl Into<String>,
        no_second_person: bool,
    ) -> Self {
        Self {
            accepted_failing,
            accepted_unchecked: None,
            at,
            by,
            checked: None,
            content_hash: content_hash.into(),
            examples: None,
            no_second_person,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SignOffView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("accepted_failing")?;
        let field_1 = fields.optional("accepted_unchecked")?;
        let field_2 = fields.required("at")?;
        let field_3 = fields.required("by")?;
        let field_4 = fields.optional("checked")?;
        let field_5 = fields.required("content_hash")?;
        let field_6 = fields.optional("examples")?;
        let field_7 = fields.required("no_second_person")?;
        let rest = fields.rest()?;
        Ok(Self {
            accepted_failing: field_0,
            accepted_unchecked: field_1,
            at: field_2,
            by: field_3,
            checked: field_4,
            content_hash: field_5,
            examples: field_6,
            no_second_person: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SignOffView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("accepted_failing", &self.accepted_failing)?;
        crate::models::codec::put_some(out, "accepted_unchecked", &self.accepted_unchecked)?;
        out.put("at", &self.at)?;
        out.put("by", &self.by)?;
        crate::models::codec::put_some(out, "checked", &self.checked)?;
        out.put("content_hash", &self.content_hash)?;
        crate::models::codec::put_some(out, "examples", &self.examples)?;
        out.put("no_second_person", &self.no_second_person)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SignOffView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SignOffView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
