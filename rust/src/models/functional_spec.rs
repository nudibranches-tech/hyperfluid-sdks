// this file is @generated
use super::{
    access_entry::AccessEntry, example::Example, need::Need, purpose::Purpose, screen::Screen,
    ygg_rule::YggRule,
};

#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct FunctionalSpec {
    pub access: Option<Vec<AccessEntry>>,

    pub examples: Option<Vec<Example>>,

    pub needs: Option<Vec<Need>>,

    pub purpose: Option<Purpose>,

    pub rules: Option<Vec<YggRule>>,

    pub screens: Option<Vec<Screen>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FunctionalSpec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            access: None,
            examples: None,
            needs: None,
            purpose: None,
            rules: None,
            screens: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FunctionalSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("access")?;
        let field_1 = fields.optional("examples")?;
        let field_2 = fields.optional("needs")?;
        let field_3 = fields.optional("purpose")?;
        let field_4 = fields.optional("rules")?;
        let field_5 = fields.optional("screens")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            examples: field_1,
            needs: field_2,
            purpose: field_3,
            rules: field_4,
            screens: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FunctionalSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "access", &self.access)?;
        crate::models::codec::put_some(out, "examples", &self.examples)?;
        crate::models::codec::put_some(out, "needs", &self.needs)?;
        crate::models::codec::put_some(out, "purpose", &self.purpose)?;
        crate::models::codec::put_some(out, "rules", &self.rules)?;
        crate::models::codec::put_some(out, "screens", &self.screens)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FunctionalSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FunctionalSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
