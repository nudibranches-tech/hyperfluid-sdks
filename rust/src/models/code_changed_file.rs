// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeChangedFile {
    pub additions: i64,

    pub deletions: i64,

    pub path: String,

    /// `added`, `deleted` or `modified`.
    pub status: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeChangedFile {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        additions: i64,
        deletions: i64,
        path: impl Into<String>,
        status: impl Into<String>,
    ) -> Self {
        Self {
            additions,
            deletions,
            path: path.into(),
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeChangedFile {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("additions")?;
        let field_1 = fields.required("deletions")?;
        let field_2 = fields.required("path")?;
        let field_3 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            additions: field_0,
            deletions: field_1,
            path: field_2,
            status: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeChangedFile {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("additions", &self.additions)?;
        out.put("deletions", &self.deletions)?;
        out.put("path", &self.path)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeChangedFile {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeChangedFile {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
