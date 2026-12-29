// this file is @generated
use super::egress_rule_dto::EgressRuleDto;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct OrganizationEgressEntryDto {
    /// Absent keeps the stored flag of the same entry (a new entry: available).
    pub applied: Option<Option<bool>>,

    /// RFC 3339, in the future: the entry stops opening anything then.
    pub expires_at: Option<Option<String>>,

    /// A platform rule taken by reference (all its rules).
    pub platform_rule: Option<Option<String>>,

    pub rule: Option<Option<EgressRuleDto>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationEgressEntryDto {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            applied: None,
            expires_at: None,
            platform_rule: None,
            rule: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `applied`.
    #[must_use]
    pub fn applied(mut self, applied: impl Into<bool>) -> Self {
        self.applied = Some(Some(applied.into()));
        self
    }

    /// Sends `applied` as `null`, clearing it.
    #[must_use]
    pub fn clear_applied(mut self) -> Self {
        self.applied = Some(None);
        self
    }

    /// Sets `expires_at`.
    #[must_use]
    pub fn expires_at(mut self, expires_at: impl Into<String>) -> Self {
        self.expires_at = Some(Some(expires_at.into()));
        self
    }

    /// Sends `expires_at` as `null`, clearing it.
    #[must_use]
    pub fn clear_expires_at(mut self) -> Self {
        self.expires_at = Some(None);
        self
    }

    /// Sets `platform_rule`.
    #[must_use]
    pub fn platform_rule(mut self, platform_rule: impl Into<String>) -> Self {
        self.platform_rule = Some(Some(platform_rule.into()));
        self
    }

    /// Sends `platform_rule` as `null`, clearing it.
    #[must_use]
    pub fn clear_platform_rule(mut self) -> Self {
        self.platform_rule = Some(None);
        self
    }

    /// Sets `rule`.
    #[must_use]
    pub fn rule(mut self, rule: impl Into<EgressRuleDto>) -> Self {
        self.rule = Some(Some(rule.into()));
        self
    }

    /// Sends `rule` as `null`, clearing it.
    #[must_use]
    pub fn clear_rule(mut self) -> Self {
        self.rule = Some(None);
        self
    }
}

impl crate::models::codec::Decode for OrganizationEgressEntryDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("applied")?;
        let field_1 = fields.nullable("expires_at")?;
        let field_2 = fields.nullable("platform_rule")?;
        let field_3 = fields.nullable("rule")?;
        let rest = fields.rest()?;
        Ok(Self {
            applied: field_0,
            expires_at: field_1,
            platform_rule: field_2,
            rule: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrganizationEgressEntryDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "applied", &self.applied)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        crate::models::codec::put_some(out, "platform_rule", &self.platform_rule)?;
        crate::models::codec::put_some(out, "rule", &self.rule)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrganizationEgressEntryDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrganizationEgressEntryDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
