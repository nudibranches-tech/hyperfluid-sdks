// this file is @generated
use super::{fix_target::FixTarget, resource_ref::ResourceRef};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SuggestedFix {
    pub resource: ResourceRef,

    pub target: FixTarget,

    /// At most 200 characters.
    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SuggestedFix {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        resource: ResourceRef,
        target: impl Into<FixTarget>,
        text: impl Into<String>,
    ) -> Self {
        Self {
            resource,
            target: target.into(),
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SuggestedFix {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("resource")?;
        let field_1 = fields.required("target")?;
        let field_2 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            resource: field_0,
            target: field_1,
            text: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SuggestedFix {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("resource", &self.resource)?;
        out.put("target", &self.target)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SuggestedFix {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SuggestedFix {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
