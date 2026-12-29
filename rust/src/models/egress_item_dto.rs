// this file is @generated
use super::{
    egress_item_status_dto::EgressItemStatusDto, egress_rule_dto::EgressRuleDto,
    egress_waiting_for_dto::EgressWaitingForDto,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressItemDto {
    pub comment: Option<String>,

    /// `example.com:443/TCP`.
    pub destination: String,

    pub expires_at: Option<String>,

    pub held_by_environment: bool,

    /// The organization's list holds it (the environment's list must too).
    pub held_by_organization: bool,

    /// Stable identity of the item inside its list (destination and port entry).
    pub key: String,

    pub list: String,

    /// The platform offers it: a reviewer of the organization may accept it alone.
    pub offered_by_platform: bool,

    pub reviewed_at: Option<String>,

    pub reviewed_by: Option<String>,

    pub rule: EgressRuleDto,

    pub status: EgressItemStatusDto,

    pub waiting_for: Option<EgressWaitingForDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressItemDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: impl Into<String>,
        held_by_environment: bool,
        held_by_organization: bool,
        key: impl Into<String>,
        list: impl Into<String>,
        offered_by_platform: bool,
        rule: EgressRuleDto,
        status: impl Into<EgressItemStatusDto>,
    ) -> Self {
        Self {
            comment: None,
            destination: destination.into(),
            expires_at: None,
            held_by_environment,
            held_by_organization,
            key: key.into(),
            list: list.into(),
            offered_by_platform,
            reviewed_at: None,
            reviewed_by: None,
            rule,
            status: status.into(),
            waiting_for: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressItemDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("comment")?;
        let field_1 = fields.required("destination")?;
        let field_2 = fields.optional("expires_at")?;
        let field_3 = fields.required("held_by_environment")?;
        let field_4 = fields.required("held_by_organization")?;
        let field_5 = fields.required("key")?;
        let field_6 = fields.required("list")?;
        let field_7 = fields.required("offered_by_platform")?;
        let field_8 = fields.optional("reviewed_at")?;
        let field_9 = fields.optional("reviewed_by")?;
        let field_10 = fields.required("rule")?;
        let field_11 = fields.required("status")?;
        let field_12 = fields.optional("waiting_for")?;
        let rest = fields.rest()?;
        Ok(Self {
            comment: field_0,
            destination: field_1,
            expires_at: field_2,
            held_by_environment: field_3,
            held_by_organization: field_4,
            key: field_5,
            list: field_6,
            offered_by_platform: field_7,
            reviewed_at: field_8,
            reviewed_by: field_9,
            rule: field_10,
            status: field_11,
            waiting_for: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressItemDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "comment", &self.comment)?;
        out.put("destination", &self.destination)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        out.put("held_by_environment", &self.held_by_environment)?;
        out.put("held_by_organization", &self.held_by_organization)?;
        out.put("key", &self.key)?;
        out.put("list", &self.list)?;
        out.put("offered_by_platform", &self.offered_by_platform)?;
        crate::models::codec::put_some(out, "reviewed_at", &self.reviewed_at)?;
        crate::models::codec::put_some(out, "reviewed_by", &self.reviewed_by)?;
        out.put("rule", &self.rule)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "waiting_for", &self.waiting_for)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressItemDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressItemDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
