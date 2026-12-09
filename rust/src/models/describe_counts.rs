// this file is @generated

/// How many proposals stand where.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DescribeCounts {
    pub dropped: i32,

    /// Proposed, read from files (not the Assistant), and keepable: "Keep all from files (n)".
    pub from_files: i32,

    pub kept: i32,

    pub proposed: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DescribeCounts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(dropped: i32, from_files: i32, kept: i32, proposed: i32) -> Self {
        Self {
            dropped,
            from_files,
            kept,
            proposed,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DescribeCounts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("dropped")?;
        let field_1 = fields.required("from_files")?;
        let field_2 = fields.required("kept")?;
        let field_3 = fields.required("proposed")?;
        let rest = fields.rest()?;
        Ok(Self {
            dropped: field_0,
            from_files: field_1,
            kept: field_2,
            proposed: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DescribeCounts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("dropped", &self.dropped)?;
        out.put("from_files", &self.from_files)?;
        out.put("kept", &self.kept)?;
        out.put("proposed", &self.proposed)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DescribeCounts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DescribeCounts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
