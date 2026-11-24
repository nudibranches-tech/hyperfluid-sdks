// this file is @generated
use super::{
    bucket_option_unavailable::BucketOptionUnavailable, lifecycle_rule_input::LifecycleRuleInput,
};

/// A bucket's lifecycle rules, the platform's own abort rule hidden.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketLifecycleResponse {
    /// Whether the rules can be changed on this bucket.
    pub available: bool,

    /// The backend does not hold `rules` yet: they are being applied, or
    /// the storage refused them.
    pub pending: bool,

    /// Hyperfluid aborts unfinished uploads after this many days on every
    /// bucket; a user rule cannot ask for longer.
    pub platform_abort_incomplete_multipart_days: i32,

    /// The rules asked for, when Hyperfluid manages the bucket's lifecycle:
    /// held by the backend, still being applied, or refused (`pending` says
    /// whether the backend holds them; the bucket's `config_applied` tells a
    /// refusal). On a bucket whose rules were set outside Hyperfluid, the
    /// rules the backend holds.
    pub rules: Vec<LifecycleRuleInput>,

    /// The storage classes a transition may name on the bucket's zone.
    /// Empty: the zone offers no transition.
    pub transition_classes: Vec<String>,

    /// The minimum object size a transition applies to, fixed by the
    /// platform.
    pub transition_minimum_object_size: String,

    pub unavailable_reason: Option<BucketOptionUnavailable>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketLifecycleResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available: bool,
        pending: bool,
        platform_abort_incomplete_multipart_days: i32,
        rules: Vec<LifecycleRuleInput>,
        transition_classes: Vec<String>,
        transition_minimum_object_size: impl Into<String>,
    ) -> Self {
        Self {
            available,
            pending,
            platform_abort_incomplete_multipart_days,
            rules,
            transition_classes,
            transition_minimum_object_size: transition_minimum_object_size.into(),
            unavailable_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketLifecycleResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.required("pending")?;
        let field_2 = fields.required("platform_abort_incomplete_multipart_days")?;
        let field_3 = fields.required("rules")?;
        let field_4 = fields.required("transition_classes")?;
        let field_5 = fields.required("transition_minimum_object_size")?;
        let field_6 = fields.optional("unavailable_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            pending: field_1,
            platform_abort_incomplete_multipart_days: field_2,
            rules: field_3,
            transition_classes: field_4,
            transition_minimum_object_size: field_5,
            unavailable_reason: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketLifecycleResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        out.put("pending", &self.pending)?;
        out.put(
            "platform_abort_incomplete_multipart_days",
            &self.platform_abort_incomplete_multipart_days,
        )?;
        out.put("rules", &self.rules)?;
        out.put("transition_classes", &self.transition_classes)?;
        out.put(
            "transition_minimum_object_size",
            &self.transition_minimum_object_size,
        )?;
        crate::models::codec::put_some(out, "unavailable_reason", &self.unavailable_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketLifecycleResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketLifecycleResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
