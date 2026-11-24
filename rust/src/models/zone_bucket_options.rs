// this file is @generated
use super::{encryption_at_rest::EncryptionAtRest, option_availability::OptionAvailability};

/// What the create page may offer on a bucket of one zone, decided by the
/// same gates as the REST create and the bucket doors.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ZoneBucketOptions {
    pub encryption_at_rest: EncryptionAtRest,

    pub lifecycle: OptionAvailability,

    /// Transition targets the zone offers: its reported storage classes minus
    /// `STANDARD`. Empty: the editor hides transitions.
    pub lifecycle_transition_classes: Vec<String>,

    pub object_lock: OptionAvailability,

    pub tags: OptionAvailability,

    pub versioning: OptionAvailability,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ZoneBucketOptions {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        encryption_at_rest: impl Into<EncryptionAtRest>,
        lifecycle: OptionAvailability,
        lifecycle_transition_classes: Vec<String>,
        object_lock: OptionAvailability,
        tags: OptionAvailability,
        versioning: OptionAvailability,
    ) -> Self {
        Self {
            encryption_at_rest: encryption_at_rest.into(),
            lifecycle,
            lifecycle_transition_classes,
            object_lock,
            tags,
            versioning,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ZoneBucketOptions {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("encryption_at_rest")?;
        let field_1 = fields.required("lifecycle")?;
        let field_2 = fields.required("lifecycle_transition_classes")?;
        let field_3 = fields.required("object_lock")?;
        let field_4 = fields.required("tags")?;
        let field_5 = fields.required("versioning")?;
        let rest = fields.rest()?;
        Ok(Self {
            encryption_at_rest: field_0,
            lifecycle: field_1,
            lifecycle_transition_classes: field_2,
            object_lock: field_3,
            tags: field_4,
            versioning: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ZoneBucketOptions {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("encryption_at_rest", &self.encryption_at_rest)?;
        out.put("lifecycle", &self.lifecycle)?;
        out.put(
            "lifecycle_transition_classes",
            &self.lifecycle_transition_classes,
        )?;
        out.put("object_lock", &self.object_lock)?;
        out.put("tags", &self.tags)?;
        out.put("versioning", &self.versioning)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ZoneBucketOptions {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ZoneBucketOptions {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
