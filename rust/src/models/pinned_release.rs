// this file is @generated

/// The release an environment runs: what it is, who put it there and when.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PinnedRelease {
    /// Absent when the pin did not record the time.
    pub at: Option<chrono::DateTime<chrono::Utc>>,

    /// Absent when the pin did not record the person.
    pub by: Option<uuid::Uuid>,

    pub id: uuid::Uuid,

    pub number: Option<i32>,

    pub patch: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PinnedRelease {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: uuid::Uuid, patch: i32) -> Self {
        Self {
            at: None,
            by: None,
            id,
            number: None,
            patch,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PinnedRelease {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("at")?;
        let field_1 = fields.optional("by")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.optional("number")?;
        let field_4 = fields.required("patch")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            by: field_1,
            id: field_2,
            number: field_3,
            patch: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PinnedRelease {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "at", &self.at)?;
        crate::models::codec::put_some(out, "by", &self.by)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "number", &self.number)?;
        out.put("patch", &self.patch)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PinnedRelease {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PinnedRelease {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
