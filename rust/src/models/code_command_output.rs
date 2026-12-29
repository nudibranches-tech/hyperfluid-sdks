// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeCommandOutput {
    /// Where the next read starts.
    pub cursor: i64,

    /// What the command printed, standard output and errors together.
    pub output: String,

    /// More was printed than one read returns: `output` is its last 64 KiB, and
    /// does not follow the previous read.
    pub skipped: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeCommandOutput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(cursor: i64, output: impl Into<String>, skipped: bool) -> Self {
        Self {
            cursor,
            output: output.into(),
            skipped,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeCommandOutput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cursor")?;
        let field_1 = fields.required("output")?;
        let field_2 = fields.required("skipped")?;
        let rest = fields.rest()?;
        Ok(Self {
            cursor: field_0,
            output: field_1,
            skipped: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeCommandOutput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cursor", &self.cursor)?;
        out.put("output", &self.output)?;
        out.put("skipped", &self.skipped)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeCommandOutput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeCommandOutput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
