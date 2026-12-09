// this file is @generated

/// One line of the release notes, with the Change it comes from.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Line {
    pub author: uuid::Uuid,

    pub change_id: uuid::Uuid,

    /// `C-<n>`.
    pub change_number: i32,

    /// The Spec item the line is about (`<feature>/<kind>/<id>`); absent on a line that names no
    /// item (a Withdrawn Change, a note for users).
    pub item_key: Option<String>,

    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Line {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        author: uuid::Uuid,
        change_id: uuid::Uuid,
        change_number: i32,
        text: impl Into<String>,
    ) -> Self {
        Self {
            author,
            change_id,
            change_number,
            item_key: None,
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Line {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("author")?;
        let field_1 = fields.required("change_id")?;
        let field_2 = fields.required("change_number")?;
        let field_3 = fields.optional("item_key")?;
        let field_4 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            author: field_0,
            change_id: field_1,
            change_number: field_2,
            item_key: field_3,
            text: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Line {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("author", &self.author)?;
        out.put("change_id", &self.change_id)?;
        out.put("change_number", &self.change_number)?;
        crate::models::codec::put_some(out, "item_key", &self.item_key)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Line {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Line {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
