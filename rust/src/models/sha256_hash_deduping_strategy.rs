// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct Sha256HashDedupingStrategy {
    /// Whether to flatten directory structure (true) or preserve it (false)
    pub flatten: bool,

    /// Number of characters from SHA256 hash to use as suffix
    pub length: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Sha256HashDedupingStrategy {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(flatten: bool, length: i64) -> Self {
        Self {
            flatten,
            length,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Sha256HashDedupingStrategy {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("flatten")?;
        let field_1 = fields.required("length")?;
        let rest = fields.rest()?;
        Ok(Self {
            flatten: field_0,
            length: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Sha256HashDedupingStrategy {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("flatten", &self.flatten)?;
        out.put("length", &self.length)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Sha256HashDedupingStrategy {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Sha256HashDedupingStrategy {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
