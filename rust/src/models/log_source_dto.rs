// this file is @generated

/// A (pod, container) log source in scope, with a hit count — powers the logs
/// explorer's source dropdown (ADR-0020). Independent of the active
/// search/level/source filters so the dropdown stays stable.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogSourceDto {
    pub container: Option<String>,

    pub hits: i64,

    pub pod: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogSourceDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(hits: i64) -> Self {
        Self {
            container: None,
            hits,
            pod: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogSourceDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("container")?;
        let field_1 = fields.required("hits")?;
        let field_2 = fields.optional("pod")?;
        let rest = fields.rest()?;
        Ok(Self {
            container: field_0,
            hits: field_1,
            pod: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogSourceDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "container", &self.container)?;
        out.put("hits", &self.hits)?;
        crate::models::codec::put_some(out, "pod", &self.pod)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogSourceDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogSourceDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
