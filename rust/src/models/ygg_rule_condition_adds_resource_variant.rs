// this file is @generated
use super::ygg_resource_kind::YggResourceKind;

/// The app has a resource of this kind (a database, a bucket, a secret, a model).
#[derive(Clone, Debug, PartialEq)]
pub struct YggRuleConditionAddsResourceVariant {
    pub kind: YggResourceKind,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl YggRuleConditionAddsResourceVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<YggResourceKind>) -> Self {
        Self {
            kind: kind.into(),
            r#type: "adds_resource".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for YggRuleConditionAddsResourceVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for YggRuleConditionAddsResourceVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for YggRuleConditionAddsResourceVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for YggRuleConditionAddsResourceVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
