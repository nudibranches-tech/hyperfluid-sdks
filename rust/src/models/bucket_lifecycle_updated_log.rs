// this file is @generated
use super::lifecycle_rule_audit::LifecycleRuleAudit;

/// Audit payload of a lifecycle change: the rules before and after.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketLifecycleUpdatedLog {
    /// `user:<user id>` or `sa:<client id>`.
    pub actor: String,

    pub current: Option<Vec<LifecycleRuleAudit>>,

    /// `console` (REST) or `s3` (delegated).
    pub origin: String,

    pub previous: Option<Vec<LifecycleRuleAudit>>,

    /// `<environment slug>/<object name>`.
    pub resource_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketLifecycleUpdatedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor: impl Into<String>,
        origin: impl Into<String>,
        resource_id: impl Into<String>,
    ) -> Self {
        Self {
            actor: actor.into(),
            current: None,
            origin: origin.into(),
            previous: None,
            resource_id: resource_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketLifecycleUpdatedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor")?;
        let field_1 = fields.optional("current")?;
        let field_2 = fields.required("origin")?;
        let field_3 = fields.optional("previous")?;
        let field_4 = fields.required("resource_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            current: field_1,
            origin: field_2,
            previous: field_3,
            resource_id: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketLifecycleUpdatedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor", &self.actor)?;
        crate::models::codec::put_some(out, "current", &self.current)?;
        out.put("origin", &self.origin)?;
        crate::models::codec::put_some(out, "previous", &self.previous)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketLifecycleUpdatedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketLifecycleUpdatedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
