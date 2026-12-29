// this file is @generated
use super::{egress_level_source_dto::EgressLevelSourceDto, egress_rule_dto::EgressRuleDto};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LevelItemDto {
    pub accepted_at: Option<String>,

    /// Who wrote the organization's entry (an acceptance), when recorded.
    pub accepted_by: Option<String>,

    pub applied: bool,

    pub destination: String,

    pub expires_at: Option<String>,

    /// The platform rule the item comes from (`platform`,
    /// `platform_rule_reference`).
    pub reference: Option<String>,

    pub rule: EgressRuleDto,

    pub source: EgressLevelSourceDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LevelItemDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        applied: bool,
        destination: impl Into<String>,
        rule: EgressRuleDto,
        source: impl Into<EgressLevelSourceDto>,
    ) -> Self {
        Self {
            accepted_at: None,
            accepted_by: None,
            applied,
            destination: destination.into(),
            expires_at: None,
            reference: None,
            rule,
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LevelItemDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("accepted_at")?;
        let field_1 = fields.optional("accepted_by")?;
        let field_2 = fields.required("applied")?;
        let field_3 = fields.required("destination")?;
        let field_4 = fields.optional("expires_at")?;
        let field_5 = fields.optional("reference")?;
        let field_6 = fields.required("rule")?;
        let field_7 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            accepted_at: field_0,
            accepted_by: field_1,
            applied: field_2,
            destination: field_3,
            expires_at: field_4,
            reference: field_5,
            rule: field_6,
            source: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LevelItemDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "accepted_at", &self.accepted_at)?;
        crate::models::codec::put_some(out, "accepted_by", &self.accepted_by)?;
        out.put("applied", &self.applied)?;
        out.put("destination", &self.destination)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        crate::models::codec::put_some(out, "reference", &self.reference)?;
        out.put("rule", &self.rule)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LevelItemDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LevelItemDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
