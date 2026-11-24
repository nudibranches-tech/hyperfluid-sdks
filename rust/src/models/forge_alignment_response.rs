// this file is @generated

/// `GET /volume-backup-alignment`: which of the forge's points its database can come back to.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ForgeAlignmentResponse {
    /// The completed points of the forge's volume whose time the archive reaches.
    pub covered: Vec<String>,

    pub database_name: String,

    /// The newest of them.
    pub proposed: Option<String>,

    /// The latest: now while archiving is healthy, else the last base backup.
    pub window_end: Option<chrono::DateTime<chrono::Utc>>,

    /// The earliest instant the database's archive replays to; `null` when it holds nothing.
    pub window_start: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ForgeAlignmentResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(covered: Vec<String>, database_name: impl Into<String>) -> Self {
        Self {
            covered,
            database_name: database_name.into(),
            proposed: None,
            window_end: None,
            window_start: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ForgeAlignmentResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("covered")?;
        let field_1 = fields.required("database_name")?;
        let field_2 = fields.optional("proposed")?;
        let field_3 = fields.optional("window_end")?;
        let field_4 = fields.optional("window_start")?;
        let rest = fields.rest()?;
        Ok(Self {
            covered: field_0,
            database_name: field_1,
            proposed: field_2,
            window_end: field_3,
            window_start: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ForgeAlignmentResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("covered", &self.covered)?;
        out.put("database_name", &self.database_name)?;
        crate::models::codec::put_some(out, "proposed", &self.proposed)?;
        crate::models::codec::put_some(out, "window_end", &self.window_end)?;
        crate::models::codec::put_some(out, "window_start", &self.window_start)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ForgeAlignmentResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ForgeAlignmentResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
