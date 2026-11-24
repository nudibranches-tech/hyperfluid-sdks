// this file is @generated
use super::lifecycle_rule_input::LifecycleRuleInput;

#[derive(Clone, Debug, PartialEq)]
pub struct SetBucketLifecycleRequest {
    /// The whole new set of rules (S3 semantics: it replaces the old one).
    pub rules: Vec<LifecycleRuleInput>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetBucketLifecycleRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(rules: Vec<LifecycleRuleInput>) -> Self {
        Self {
            rules,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetBucketLifecycleRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("rules")?;
        let rest = fields.rest()?;
        Ok(Self {
            rules: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetBucketLifecycleRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("rules", &self.rules)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetBucketLifecycleRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetBucketLifecycleRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
