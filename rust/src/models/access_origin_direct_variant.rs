// this file is @generated
use super::{approval_rule_key::ApprovalRuleKey, principal_ref::PrincipalRef};

/// Written by a member or a service account without a request.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessOriginDirectVariant {
    pub at: Option<chrono::DateTime<chrono::Utc>>,

    pub by: Option<PrincipalRef>,

    pub bypassed_rule: Option<ApprovalRuleKey>,

    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessOriginDirectVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            at: None,
            by: None,
            bypassed_rule: None,
            kind: "direct".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessOriginDirectVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("at")?;
        let field_1 = fields.optional("by")?;
        let field_2 = fields.optional("bypassed_rule")?;
        let field_3 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            by: field_1,
            bypassed_rule: field_2,
            kind: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessOriginDirectVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "at", &self.at)?;
        crate::models::codec::put_some(out, "by", &self.by)?;
        crate::models::codec::put_some(out, "bypassed_rule", &self.bypassed_rule)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessOriginDirectVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessOriginDirectVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

/// Sets `kind` to `direct`.
impl Default for AccessOriginDirectVariant {
    fn default() -> Self {
        Self {
            at: Default::default(),
            by: Default::default(),
            bypassed_rule: Default::default(),
            kind: "direct".into(),
            extra: serde_json::Map::new(),
        }
    }
}
