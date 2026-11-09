// this file is @generated

/// Ids of the entries the caller has just read (the dialog's content).
#[derive(Clone, Debug, PartialEq)]
pub struct AcknowledgeChangelogsRequest {
    /// 1 to 100 entry ids. Ids that are not published entries are ignored.
    pub entry_ids: Vec<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AcknowledgeChangelogsRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(entry_ids: Vec<uuid::Uuid>) -> Self {
        Self {
            entry_ids,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AcknowledgeChangelogsRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("entry_ids")?;
        let rest = fields.rest()?;
        Ok(Self {
            entry_ids: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AcknowledgeChangelogsRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("entry_ids", &self.entry_ids)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AcknowledgeChangelogsRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AcknowledgeChangelogsRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
