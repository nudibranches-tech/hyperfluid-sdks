// this file is @generated
use super::environment_classification::EnvironmentClassification;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EnvironmentRef {
    pub classification: EnvironmentClassification,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EnvironmentRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        classification: impl Into<EnvironmentClassification>,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            classification: classification.into(),
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EnvironmentRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("classification")?;
        let field_1 = fields.required("slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            classification: field_0,
            slug: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EnvironmentRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("classification", &self.classification)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EnvironmentRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EnvironmentRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
